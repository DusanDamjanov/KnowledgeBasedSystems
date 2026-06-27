package com.ftn.winerec.model;

public class AgingAdvice {
    private Wine wine;
    private String status;
    private int currentAgeYears;
    private int optimalFrom;
    private int optimalTo;
    private int upperLimit;
    private String message;

    public AgingAdvice() {}

    public AgingAdvice(Wine wine, String status, int currentAgeYears,
                       int optimalFrom, int optimalTo, int upperLimit, String message) {
        this.wine = wine;
        this.status = status;
        this.currentAgeYears = currentAgeYears;
        this.optimalFrom = optimalFrom;
        this.optimalTo = optimalTo;
        this.upperLimit = upperLimit;
        this.message = message;
    }

    public Wine getWine()             { return wine; }
    public String getStatus()         { return status; }
    public int getCurrentAgeYears()   { return currentAgeYears; }
    public int getOptimalFrom()       { return optimalFrom; }
    public int getOptimalTo()         { return optimalTo; }
    public int getUpperLimit()        { return upperLimit; }
    public String getMessage()        { return message; }
}
