package com.ftn.winerec.model;

public class Recommendation {
    private User user;
    private Wine wine;
    private int score;// 0-100
    private String explanation;
    private boolean regionBonusApplied;

    public Recommendation() {}

    public Recommendation(User user, Wine wine, int score, String explanation) {
        this.user = user;
        this.wine = wine;
        this.score = score;
        this.explanation = explanation;
        this.regionBonusApplied = false;
    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Wine getWine() { return wine; }
    public void setWine(Wine wine) { this.wine = wine; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }

    public boolean isRegionBonusApplied() { return regionBonusApplied; }
    public void setRegionBonusApplied(boolean regionBonusApplied) {
        this.regionBonusApplied = regionBonusApplied;
    }

    @Override
    public String toString() {
        return "Recommendation{" + wine.getName() + " | score=" + score + " | " + explanation + "}";
    }
}
