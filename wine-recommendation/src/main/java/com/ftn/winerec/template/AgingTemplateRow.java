package com.ftn.winerec.template;

public class AgingTemplateRow {
    private String grape;
    private int minYearsToOpen;
    private int optimalFrom;
    private int optimalTo;
    private int upperLimit;

    public AgingTemplateRow() {}

    public AgingTemplateRow(String grape, int minYearsToOpen,
                            int optimalFrom, int optimalTo, int upperLimit) {
        this.grape = grape;
        this.minYearsToOpen = minYearsToOpen;
        this.optimalFrom = optimalFrom;
        this.optimalTo = optimalTo;
        this.upperLimit = upperLimit;
    }

    public String getGrape()          { return grape; }
    public int getMinYearsToOpen()    { return minYearsToOpen; }
    public int getOptimalFrom()       { return optimalFrom; }
    public int getOptimalTo()         { return optimalTo; }
    public int getUpperLimit()        { return upperLimit; }
}
