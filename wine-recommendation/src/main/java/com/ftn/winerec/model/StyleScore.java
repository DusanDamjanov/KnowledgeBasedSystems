package com.ftn.winerec.model;

public class StyleScore {
    private Wine wine;
    private User user;
    private int points;

    public StyleScore() {}

    public StyleScore(Wine wine, User user, int points) {
        this.wine = wine;
        this.user = user;
        this.points = points;
    }

    public Wine getWine() { return wine; }
    public void setWine(Wine wine) { this.wine = wine; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }

    @Override
    public String toString() {
        return "StyleScore{" + wine.getName() + " = " + points + "}";
    }
}
