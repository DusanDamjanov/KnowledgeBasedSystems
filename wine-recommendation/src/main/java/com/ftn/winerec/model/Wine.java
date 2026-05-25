package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.Body;
import com.ftn.winerec.model.enums.WineType;

public class Wine {
    private String name;
    private String grape;
    private String region;
    private int vintage;
    private double alcohol;    // %
    private double sugar;      // g/l
    private double acidity;    // g/l
    private int tannins;       // 1-10
    private Body body;
    private WineType wineType;
    private double price;      // EUR

    public Wine() {}

    public Wine(String name, String grape, String region, int vintage,
                double alcohol, double sugar, double acidity, int tannins,
                Body body, WineType wineType, double price) {
        this.name = name;
        this.grape = grape;
        this.region = region;
        this.vintage = vintage;
        this.alcohol = alcohol;
        this.sugar = sugar;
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

    public double getAlcohol() { return alcohol; }
    public void setAlcohol(double alcohol) { this.alcohol = alcohol; }

    public double getSugar() { return sugar; }
    public void setSugar(double sugar) { this.sugar = sugar; }

    public double getAcidity() { return acidity; }
    public void setAcidity(double acidity) { this.acidity = acidity; }

    public int getTannins() { return tannins; }
    public void setTannins(int tannins) { this.tannins = tannins; }

    public Body getBody() { return body; }
    public void setBody(Body body) { this.body = body; }

    public WineType getWineType() { return wineType; }
    public void setWineType(WineType wineType) { this.wineType = wineType; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() { return "Wine{" + name + ", " + grape + ", " + region + "}"; }
}
