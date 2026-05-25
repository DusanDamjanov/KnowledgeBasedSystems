package com.ftn.winerec.model;

import org.kie.api.definition.type.Position;


public class RegionHierarchy {
    @Position(0)
    private String child;
    @Position(1)
    private String parent;

    public RegionHierarchy() {}

    public RegionHierarchy(String child, String parent) {
        this.child = child;
        this.parent = parent;
    }

    public String getChild() { return child; }
    public void setChild(String child) { this.child = child; }

    public String getParent() { return parent; }
    public void setParent(String parent) { this.parent = parent; }

    @Override
    public String toString() { return child + " -> " + parent; }
}
