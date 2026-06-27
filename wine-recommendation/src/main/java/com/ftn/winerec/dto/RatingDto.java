package com.ftn.winerec.dto;

public class RatingDto {
    private String wineName;
    private int score;

    public String getWineName()       { return wineName; }
    public void setWineName(String v) { this.wineName = v; }
    public int getScore()             { return score; }
    public void setScore(int v)       { this.score = v; }
}
