package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.ScoreComponentType;

public class ScoreComponent {
    private User user;
    private Wine wine;
    private RecommendationRequest request;
    private ScoreComponentType type;
    private int points;
    private String explanation;
    private String producedByRule;

    public ScoreComponent() {
    }

    public ScoreComponent(User user, Wine wine, ScoreComponentType type,
                          int points, String explanation, String producedByRule) {
        this(null, user, wine, type, points, explanation, producedByRule);
    }

    public ScoreComponent(RecommendationRequest request, User user, Wine wine, ScoreComponentType type,
                          int points, String explanation, String producedByRule) {
        this.request = request;
        this.user = user;
        this.wine = wine;
        this.type = type;
        this.points = points;
        this.explanation = explanation;
        this.producedByRule = producedByRule;
    }

    public RecommendationRequest getRequest() {
        return request;
    }

    public void setRequest(RecommendationRequest request) {
        this.request = request;
    }

    public User getUser() {
        return user;
    }

    public Wine getWine() {
        return wine;
    }

    public ScoreComponentType getType() {
        return type;
    }

    public int getPoints() {
        return points;
    }

    public String getExplanation() {
        return explanation;
    }

    public String getProducedByRule() {
        return producedByRule;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setWine(Wine wine) {
        this.wine = wine;
    }

    public void setType(ScoreComponentType type) {
        this.type = type;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public void setProducedByRule(String producedByRule) {
        this.producedByRule = producedByRule;
    }
}