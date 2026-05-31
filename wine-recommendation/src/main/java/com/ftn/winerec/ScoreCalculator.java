package com.ftn.winerec;

import com.ftn.winerec.model.Wine;
import com.ftn.winerec.model.enums.AffinityLevel;
import com.ftn.winerec.model.enums.BodyPreference;
import com.ftn.winerec.model.enums.Occasion;
import com.ftn.winerec.model.enums.StyleCategory;
import com.ftn.winerec.model.enums.WineType;

/**
 * Computes a graded recommendation score for a wine. Each component returns
 * points that VARY per wine, so two different wines get two different scores
 * (unlike a fixed literal). Point budget:
 *
 *   style match   0-35   (how well the wine fits the profile's style)
 *   affinity      0-25   (HIGH / MEDIUM / LOW for the wine's grape)
 *   occasion      0-20   (how the wine fits the requested occasion)
 *   budget pos.   0-10   (where the price sits within the budget range)
 *   ------------------
 *   base total    0-90
 *
 * A recognized-region bonus (+10, applied by rule R6) can push the final
 * score up to 100. The base total is what the recommendation threshold
 * (>= 60) is checked against.
 */
public class ScoreCalculator {

    //style match (0-35)

    public static int styleMatch(Wine w, StyleCategory style) {
        if (style == null) return 0;
        switch (style) {
            case BOLD_RED:      return boldRed(w);
            case ELEGANT_RED:   return elegantRed(w);
            case FRESH_WHITE:   return freshWhite(w);
            case AROMATIC_WHITE:return aromaticWhite(w);
            case RICH_WHITE:    return richWhite(w);
            case SWEET_DESSERT: return sweetDessert(w);
            default:            return 0;
        }
    }

    private static int boldRed(Wine w) {
        int p = 0;
        if (w.getWineType() == WineType.RED) p += 12;
        if (w.getBody() == BodyPreference.FULL) p += 12;
        else if (w.getBody() == BodyPreference.MEDIUM) p += 6;        // partial
        if (w.getTannins() >= 7) p += 11;
        else if (w.getTannins() >= 5) p += 6;               // partial
        return Math.min(35, p);
    }

    private static int elegantRed(Wine w) {
        int p = 0;
        if (w.getWineType() == WineType.RED) p += 12;
        if (w.getBody() == BodyPreference.LIGHT || w.getBody() == BodyPreference.MEDIUM) p += 12;
        if (w.getTannins() <= 6) p += 6;
        if (w.getAcidity() >= 5.5) p += 5;
        return Math.min(35, p);
    }

    private static int freshWhite(Wine w) {
        int p = 0;
        if (w.getWineType() == WineType.WHITE) p += 12;
        if (w.getBody() == BodyPreference.LIGHT) p += 12;
        if (w.getAcidity() >= 6.0) p += 11;
        else if (w.getAcidity() >= 5.0) p += 6;             // partial
        return Math.min(35, p);
    }

    private static int aromaticWhite(Wine w) {
        int p = 0;
        if (w.getWineType() == WineType.WHITE) p += 12;
        if (w.getBody() == BodyPreference.LIGHT || w.getBody() == BodyPreference.MEDIUM) p += 11;
        if (w.getAcidity() >= 5.5) p += 12;
        return Math.min(35, p);
    }

    private static int richWhite(Wine w) {
        int p = 0;
        if (w.getWineType() == WineType.WHITE) p += 12;
        if (w.getBody() == BodyPreference.FULL || w.getBody() == BodyPreference.MEDIUM) p += 12;
        if (w.getAcidity() <= 6.0) p += 11;
        return Math.min(35, p);
    }

    private static int sweetDessert(Wine w) {
        int p = 0;
        if (w.getResidualSugar() >= 30) p += 20;
        else if (w.getResidualSugar() >= 10) p += 10;               // partial
        if (w.getAcidity() >= 6.0) p += 15;
        return Math.min(35, p);
    }

    //affinity (0-25)

    public static int affinityPoints(AffinityLevel level) {
        if (level == null) return 0;
        switch (level) {
            case HIGH:   return 25;
            case MEDIUM: return 15;
            case LOW:    return 5;
            default:     return 0;
        }
    }

    //occasion (0-20)

    public static int occasionPoints(Wine w, Occasion occ, double budgetMax) {
        if (occ == null) return 0;
        switch (occ) {
            case GIFT: {
                int g = 0;
                if (w.getPrice() >= 0.7 * budgetMax) g += 12;       // premium feel
                else if (w.getPrice() >= 0.5 * budgetMax) g += 6;
                if (w.getVintage() <= 2019) g += 8;                 // some age
                return Math.min(20, g);
            }
            case DINNER_FOR_TWO: {
                int d = 0;
                if (w.getAlcoholPercentage() <= 13.5) d += 10;                // not too heavy
                else d += 5;
                if (w.getPrice() >= 0.3 * budgetMax && w.getPrice() <= 0.8 * budgetMax) d += 10;
                return Math.min(20, d);
            }
            case CELEBRATION:
                return w.getWineType() == WineType.SPARKLING ? 20 : 5;
            case CASUAL: {
                int c = 0;
                if (w.getPrice() <= 0.6 * budgetMax) c += 12;       // easy on the wallet
                if (w.getTannins() <= 6) c += 8;                    // easy drinking
                return Math.min(20, c);
            }
            case INVESTMENT: {
                int inv = 0;
                if (w.getTannins() >= 7) inv += 10;                 // age-worthy structure
                if (w.getVintage() <= 2018) inv += 10;
                return Math.min(20, inv);
            }
            default:
                return 0;
        }
    }

    //budget (0-10)

    public static int budgetPoints(Wine w, double min, double max) {
        if (max <= min) return 0;
        double pos = (w.getPrice() - min) / (max - min); // 0 = cheapest, 1 = at the top
        if (pos >= 0.25 && pos <= 0.75) return 10;        // sweet spot: good value
        if (pos < 0.25) return 7;                         // very cheap
        return 5;                                         // near the top of budget
    }
}
