package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.Occasion;


public class RecommendationRequest {
    private User user;
    private double budgetMin;
    private double budgetMax;
    private Occasion occasion;

    public RecommendationRequest() {}

    public RecommendationRequest(User user, double budgetMin, double budgetMax, Occasion occasion) {
        this.user = user;
        this.budgetMin = budgetMin;
        this.budgetMax = budgetMax;
        this.occasion = occasion;
    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public double getBudgetMin() { return budgetMin; }
    public void setBudgetMin(double budgetMin) { this.budgetMin = budgetMin; }

    public double getBudgetMax() { return budgetMax; }
    public void setBudgetMax(double budgetMax) { this.budgetMax = budgetMax; }

    public Occasion getOccasion() { return occasion; }
    public void setOccasion(Occasion occasion) { this.occasion = occasion; }

    @Override
    public String toString() {
        return "RecommendationRequest{" + user.getName() + ", budget " + budgetMin
                + "-" + budgetMax + " EUR, occasion=" + occasion + "}";
    }
}
