package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.AffinityLevel;

public class Affinity {
    private User user;
    private String grape;
    private AffinityLevel level;
    private double average;

    public Affinity() {}

    public Affinity(User user, String grape, AffinityLevel level, double average) {
        this.user = user;
        this.grape = grape;
        this.level = level;
        this.average = average;
    }

//    public Affinity(User user, String grape, AffinityLevel level) {
//        this.user = user;
//        this.grape = grape;
//        this.level = level;
//        this.average = 0;
//    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getGrape() { return grape; }
    public void setGrape(String grape) { this.grape = grape; }

    public AffinityLevel getLevel() { return level; }
    public void setLevel(AffinityLevel level) { this.level = level; }

    public double getAverage() { return average; }
    public void setAverage(double average) { this.average = average; }

    @Override
    public String toString() {
        return "Affinity{" + grape + " = " + level + " (average " + average + ")}";
    }
}
