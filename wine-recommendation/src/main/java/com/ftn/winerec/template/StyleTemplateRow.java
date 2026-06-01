package com.ftn.winerec.template;

// One row of parameters for style-template.drt.
// Field names must match @{...} placeholders in the template.
public class StyleTemplateRow {
    private String styleName;
    private String matchingType;
    private String matchingBody;
    private int minTannins;
    private int points;

    public StyleTemplateRow(String styleName, String matchingType, String matchingBody,
                            int minTannins, int points) {
        this.styleName = styleName;
        this.matchingType = matchingType;
        this.matchingBody = matchingBody;
        this.minTannins = minTannins;
        this.points = points;
    }

    public String getStyleName() { return styleName; }
    public String getMatchingType() { return matchingType; }
    public String getMatchingBody() { return matchingBody; }
    public int getMinTannins() { return minTannins; }
    public int getPoints() { return points; }
}
