package com.ftn.winerec.dto;

public class ScoreComponentDto {
    private String type;
    private int points;
    private String explanation;

    public ScoreComponentDto(String type, int points, String explanation) {
        this.type = type;
        this.points = points;
        this.explanation = explanation;
    }

    public String getType() { return type; }
    public int getPoints() { return points; }
    public String getExplanation() { return explanation; }
}
