package com.ftn.winerec.template;

public class OccasionTemplateRow {
    private String occasionName;
    private String requiredWineType; // e.g. "RED", "WHITE", "SPARKLING"
    private double maxAlcohol;       // 99.0 means "no upper limit"
    private int minTannins;          // 0 means "no lower limit"
    private double minPriceRatio;    // price >= ratio * budgetMax (0.0 = any)
    private int points;

    public OccasionTemplateRow(String occasionName, String requiredWineType,
                               double maxAlcohol, int minTannins,
                               double minPriceRatio, int points) {
        this.occasionName = occasionName;
        this.requiredWineType = requiredWineType;
        this.maxAlcohol = maxAlcohol;
        this.minTannins = minTannins;
        this.minPriceRatio = minPriceRatio;
        this.points = points;
    }

    public String getOccasionName() { return occasionName; }
    public String getRequiredWineType() { return requiredWineType; }
    public double getMaxAlcohol() { return maxAlcohol; }
    public int getMinTannins() { return minTannins; }
    public double getMinPriceRatio() { return minPriceRatio; }
    public int getPoints() { return points; }
}
