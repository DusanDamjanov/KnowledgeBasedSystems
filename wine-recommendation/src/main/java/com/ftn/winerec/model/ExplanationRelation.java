package com.ftn.winerec.model;

public class ExplanationRelation {
    private String parentId;
    private String childId;

    public ExplanationRelation() {
    }

    public ExplanationRelation(String parentId, String childId) {
        this.parentId = parentId;
        this.childId = childId;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getChildId() {
        return childId;
    }

    public void setChildId(String childId) {
        this.childId = childId;
    }

    @Override
    public String toString() {
        return "ExplanationRelation{" + parentId + " -> " + childId + '}';
    }
}
