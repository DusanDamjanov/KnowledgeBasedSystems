package com.ftn.winerec.model;

import java.util.ArrayList;
import java.util.List;

public class ExplanationNode {
    private String id;
    private String ruleName;
    private String conclusion;
    private List<String> dependsOn;

    public ExplanationNode() {
        this.dependsOn = new ArrayList<>();
    }

    public ExplanationNode(String id, String ruleName, String conclusion) {
        this.id = id;
        this.ruleName = ruleName;
        this.conclusion = conclusion;
        this.dependsOn = new ArrayList<>();
    }

    public ExplanationNode(String id, String ruleName, String conclusion, List<String> dependsOn) {
        this.id = id;
        this.ruleName = ruleName;
        this.conclusion = conclusion;
        this.dependsOn = dependsOn;
    }

    public void addDependency(String dependencyId) {
        if (dependsOn == null) {
            dependsOn = new ArrayList<>();
        }

        dependsOn.add(dependencyId);
    }

    public String getId() {
        return id;
    }

    public String getRuleName() {
        return ruleName;
    }

    public String getConclusion() {
        return conclusion;
    }

    public List<String> getDependsOn() {
        return dependsOn;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public void setConclusion(String conclusion) {
        this.conclusion = conclusion;
    }

    public void setDependsOn(List<String> dependsOn) {
        this.dependsOn = dependsOn;
    }
}
