package com.ftn.winerec.dto;

public class AgingAdviceDto {
    private String wineName;
    private String grape;
    private String region;
    private int vintage;
    private double price;
    private String status;
    private int currentAgeYears;
    private int optimalFrom;
    private int optimalTo;
    private int upperLimit;
    private String message;

    public AgingAdviceDto() {}

    public AgingAdviceDto(String wineName, String grape, String region, int vintage, double price,
                          String status, int currentAgeYears,
                          int optimalFrom, int optimalTo, int upperLimit, String message) {
        this.wineName = wineName;
        this.grape = grape;
        this.region = region;
        this.vintage = vintage;
        this.price = price;
        this.status = status;
        this.currentAgeYears = currentAgeYears;
        this.optimalFrom = optimalFrom;
        this.optimalTo = optimalTo;
        this.upperLimit = upperLimit;
        this.message = message;
    }

    public String getWineName()       { return wineName; }
    public String getGrape()          { return grape; }
    public String getRegion()         { return region; }
    public int getVintage()           { return vintage; }
    public double getPrice()          { return price; }
    public String getStatus()         { return status; }
    public int getCurrentAgeYears()   { return currentAgeYears; }
    public int getOptimalFrom()       { return optimalFrom; }
    public int getOptimalTo()         { return optimalTo; }
    public int getUpperLimit()        { return upperLimit; }
    public String getMessage()        { return message; }
}
