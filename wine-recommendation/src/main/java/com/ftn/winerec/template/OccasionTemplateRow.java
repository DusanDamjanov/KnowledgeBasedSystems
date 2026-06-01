package com.ftn.winerec.template;

public class OccasionTemplateRow {
    private String occasionName;
    private String requiredWineType;
    private double maxAlcohol;
    private int minTannins;
    private int maxTannins;
    private double minBudgetRatio;
    private double maxBudgetRatio;
    private int points;
    private String description;

    public OccasionTemplateRow() {
    }

    public OccasionTemplateRow(String occasionName,
                               String requiredWineType,
                               double maxAlcohol,
                               int minTannins,
                               int maxTannins,
                               double minBudgetRatio,
                               double maxBudgetRatio,
                               int points,
                               String description) {
        this.occasionName = occasionName;
        this.requiredWineType = requiredWineType;
        this.maxAlcohol = maxAlcohol;
        this.minTannins = minTannins;
        this.maxTannins = maxTannins;
        this.minBudgetRatio = minBudgetRatio;
        this.maxBudgetRatio = maxBudgetRatio;
        this.points = points;
        this.description = description;
    }

    public String getOccasionName() {
        return occasionName;
    }

    public String getRequiredWineType() {
        return requiredWineType;
    }

    public double getMaxAlcohol() {
        return maxAlcohol;
    }

    public int getMinTannins() {
        return minTannins;
    }

    public int getMaxTannins() {
        return maxTannins;
    }

    public double getMinBudgetRatio() {
        return minBudgetRatio;
    }

    public double getMaxBudgetRatio() {
        return maxBudgetRatio;
    }

    public int getPoints() {
        return points;
    }

    public String getDescription() {
        return description;
    }
}