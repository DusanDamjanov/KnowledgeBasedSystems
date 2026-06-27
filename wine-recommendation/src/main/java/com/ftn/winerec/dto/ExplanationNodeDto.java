package com.ftn.winerec.dto;

public class ExplanationNodeDto {
    private String ruleName;
    private String conclusion;

    public ExplanationNodeDto(String ruleName, String conclusion) {
        this.ruleName = ruleName;
        this.conclusion = conclusion;
    }

    public String getRuleName() { return ruleName; }
    public String getConclusion() { return conclusion; }
}
