package com.ftn.winerec.model;

public class Rating {
    private User user;
    private Wine wine;
    private int score;// 1-10

    public Rating() {}

    public Rating(User user, Wine wine, int score) {
        this.user = user;
        this.wine = wine;
        this.score = score;
    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Wine getWine() { return wine; }
    public void setWine(Wine wine) { this.wine = wine; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    @Override
    public String toString() { return "Rating{" + wine.getName() + " = " + score + "}"; }
}
