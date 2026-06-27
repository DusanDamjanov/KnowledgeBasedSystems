package com.ftn.winerec.dto;

public class SimilarWineDto {
    private String wineName;
    private String grape;
    private String region;
    private String wineType;
    private int vintage;
    private double price;

    public SimilarWineDto(String wineName, String grape, String region,
                          String wineType, int vintage, double price) {
        this.wineName = wineName;
        this.grape = grape;
        this.region = region;
        this.wineType = wineType;
        this.vintage = vintage;
        this.price = price;
    }

    public String getWineName() { return wineName; }
    public String getGrape() { return grape; }
    public String getRegion() { return region; }
    public String getWineType() { return wineType; }
    public int getVintage() { return vintage; }
    public double getPrice() { return price; }
}
