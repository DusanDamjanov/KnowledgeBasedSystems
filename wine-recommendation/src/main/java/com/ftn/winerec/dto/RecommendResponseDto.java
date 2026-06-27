package com.ftn.winerec.dto;

import java.util.List;

public class RecommendResponseDto {
    private String wineName;
    private String grape;
    private String region;
    private int vintage;
    private double price;
    private String wineType;
    private String body;
    private int score;
    private String explanation;
    private boolean regionBonusApplied;
    private List<ScoreComponentDto> scoreComponents;
    private List<ExplanationNodeDto> explanationNodes;
    private ServingAdviceDto servingAdvice;

    public RecommendResponseDto() {}

    public String getWineName() { return wineName; }
    public void setWineName(String v) { this.wineName = v; }

    public String getGrape() { return grape; }
    public void setGrape(String v) { this.grape = v; }

    public String getRegion() { return region; }
    public void setRegion(String v) { this.region = v; }

    public int getVintage() { return vintage; }
    public void setVintage(int v) { this.vintage = v; }

    public double getPrice() { return price; }
    public void setPrice(double v) { this.price = v; }

    public String getWineType() { return wineType; }
    public void setWineType(String v) { this.wineType = v; }

    public String getBody() { return body; }
    public void setBody(String v) { this.body = v; }

    public int getScore() { return score; }
    public void setScore(int v) { this.score = v; }

    public String getExplanation() { return explanation; }
    public void setExplanation(String v) { this.explanation = v; }

    public boolean isRegionBonusApplied() { return regionBonusApplied; }
    public void setRegionBonusApplied(boolean v) { this.regionBonusApplied = v; }

    public List<ScoreComponentDto> getScoreComponents() { return scoreComponents; }
    public void setScoreComponents(List<ScoreComponentDto> v) { this.scoreComponents = v; }

    public List<ExplanationNodeDto> getExplanationNodes() { return explanationNodes; }
    public void setExplanationNodes(List<ExplanationNodeDto> v) { this.explanationNodes = v; }

    public ServingAdviceDto getServingAdvice() { return servingAdvice; }
    public void setServingAdvice(ServingAdviceDto v) { this.servingAdvice = v; }
}
