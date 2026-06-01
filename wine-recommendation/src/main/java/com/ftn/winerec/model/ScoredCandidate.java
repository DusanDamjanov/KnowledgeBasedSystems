package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.AffinityLevel;
import com.ftn.winerec.model.enums.Occasion;

public class ScoredCandidate {
    private User user;
    private Wine wine;
    private int total;
    private int stylePoints;
    private int affinityPoints;
    private int occasionPoints;
    private int budgetPoints;
    private AffinityLevel affinityLevel;
    private Occasion occasion;

    public ScoredCandidate() {}

    public ScoredCandidate(User user, Wine wine, int stylePoints, int affinityPoints,
                           int occasionPoints, int budgetPoints,
                           AffinityLevel affinityLevel, Occasion occasion) {
        this.user = user;
        this.wine = wine;
        this.stylePoints = stylePoints;
        this.affinityPoints = affinityPoints;
        this.occasionPoints = occasionPoints;
        this.budgetPoints = budgetPoints;
        this.total = stylePoints + affinityPoints + occasionPoints + budgetPoints;
        this.affinityLevel = affinityLevel;
        this.occasion = occasion;
    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Wine getWine() { return wine; }
    public void setWine(Wine wine) { this.wine = wine; }

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }

    public int getStylePoints() { return stylePoints; }
    public void setStylePoints(int stylePoints) { this.stylePoints = stylePoints; }

    public int getAffinityPoints() { return affinityPoints; }
    public void setAffinityPoints(int affinityPoints) { this.affinityPoints = affinityPoints; }

    public int getOccasionPoints() { return occasionPoints; }
    public void setOccasionPoints(int occasionPoints) { this.occasionPoints = occasionPoints; }

    public int getBudgetPoints() { return budgetPoints; }
    public void setBudgetPoints(int budgetPoints) { this.budgetPoints = budgetPoints; }

    public AffinityLevel getAffinityLevel() { return affinityLevel; }
    public void setAffinityLevel(AffinityLevel affinityLevel) { this.affinityLevel = affinityLevel; }

    public Occasion getOccasion() { return occasion; }
    public void setOccasion(Occasion occasion) { this.occasion = occasion; }

    @Override
    public String toString() {
        return "ScoredCandidate{" + wine.getName() + " = " + total + "}";
    }
}
