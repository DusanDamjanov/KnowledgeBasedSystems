package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.BodyPreference;
import com.ftn.winerec.model.enums.WineType;

public class Wine {
    private String name;
    private String grape;
    private String region;
    private int vintage;
    private double alcoholPercentage;    // %
    private double residualSugar;      // g/l
    private double acidity;    // g/l
    private int tannins;       // 1-10
    private BodyPreference body;
    private WineType wineType;
    private double price;      // EUR

    public Wine() {}

    public Wine(String name, String grape, String region, int vintage,
                double alcohol, double sugar, double acidity, int tannins,
                BodyPreference body, WineType wineType, double price) {
        this.name = name;
        this.grape = grape;
        this.region = region;
        this.vintage = vintage;
        this.alcoholPercentage = alcohol;
        this.residualSugar = sugar;
        this.acidity = acidity;
        this.tannins = tannins;
        this.body = body;
        this.wineType = wineType;
        this.price = price;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGrape() { return grape; }
    public void setGrape(String grape) { this.grape = grape; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public int getVintage() { return vintage; }
    public void setVintage(int vintage) { this.vintage = vintage; }

    public double getAlcoholPercentage() { return alcoholPercentage; }
    public void setAlcoholPercentage(double alcoholPercentage) { this.alcoholPercentage = alcoholPercentage; }

    public double getResidualSugar() { return residualSugar; }
    public void setResidualSugar(double residualSugar) { this.residualSugar = residualSugar; }

    public double getAcidity() { return acidity; }
    public void setAcidity(double acidity) { this.acidity = acidity; }

    public int getTannins() { return tannins; }
    public void setTannins(int tannins) { this.tannins = tannins; }

    public BodyPreference getBody() { return body; }
    public void setBody(BodyPreference body) { this.body = body; }

    public WineType getWineType() { return wineType; }
    public void setWineType(WineType wineType) { this.wineType = wineType; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() { return "Wine{" + name + ", " + grape + ", " + region + "}"; }
}
