package com.ftn.winerec.template;

public class StyleTemplateRow {
    private String styleName;
    private String grape;
    private String matchingWineType;
    private String matchingBody;

    private int bodyWeight;

    private double minAcidity;
    private double maxAcidity;
    private int acidityWeight;

    private int minTannins;
    private int maxTannins;
    private int tanninWeight;

    private double minSugar;
    private double maxSugar;
    private int sweetnessWeight;

    public StyleTemplateRow() {
    }

    public StyleTemplateRow(String styleName,
                            String grape,
                            String matchingWineType,
                            String matchingBody,
                            int bodyWeight,
                            double minAcidity,
                            double maxAcidity,
                            int acidityWeight,
                            int minTannins,
                            int maxTannins,
                            int tanninWeight,
                            double minSugar,
                            double maxSugar,
                            int sweetnessWeight) {
        this.styleName = styleName;
        this.grape = grape;
        this.matchingWineType = matchingWineType;
        this.matchingBody = matchingBody;
        this.bodyWeight = bodyWeight;
        this.minAcidity = minAcidity;
        this.maxAcidity = maxAcidity;
        this.acidityWeight = acidityWeight;
        this.minTannins = minTannins;
        this.maxTannins = maxTannins;
        this.tanninWeight = tanninWeight;
        this.minSugar = minSugar;
        this.maxSugar = maxSugar;
        this.sweetnessWeight = sweetnessWeight;
    }

    public String getStyleName() {
        return styleName;
    }

    public String getGrape() {
        return grape;
    }

    public String getMatchingWineType() {
        return matchingWineType;
    }

    public String getMatchingBody() {
        return matchingBody;
    }

    public int getBodyWeight() {
        return bodyWeight;
    }

    public double getMinAcidity() {
        return minAcidity;
    }

    public double getMaxAcidity() {
        return maxAcidity;
    }

    public int getAcidityWeight() {
        return acidityWeight;
    }

    public int getMinTannins() {
        return minTannins;
    }

    public int getMaxTannins() {
        return maxTannins;
    }

    public int getTanninWeight() {
        return tanninWeight;
    }

    public double getMinSugar() {
        return minSugar;
    }

    public double getMaxSugar() {
        return maxSugar;
    }

    public int getSweetnessWeight() {
        return sweetnessWeight;
    }
}