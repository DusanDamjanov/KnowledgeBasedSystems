package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.GlassType;

public class ServingAdvice {

    private Wine wine;
    private String temperature;
    private int decantingMinutes;
    private GlassType glassType;
    private String note;

    public ServingAdvice() {
    }

    public ServingAdvice(Wine wine, String temperature, int decantingMinutes,
                         GlassType glassType, String note) {
        this.wine = wine;
        this.temperature = temperature;
        this.decantingMinutes = decantingMinutes;
        this.glassType = glassType;
        this.note = note;
    }

    public Wine getWine() {
        return wine;
    }

    public String getTemperature() {
        return temperature;
    }

    public int getDecantingMinutes() {
        return decantingMinutes;
    }

    public GlassType getGlassType() {
        return glassType;
    }

    public String getNote() {
        return note;
    }

    public void setWine(Wine wine) {
        this.wine = wine;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    public void setDecantingMinutes(int decantingMinutes) {
        this.decantingMinutes = decantingMinutes;
    }

    public void setGlassType(GlassType glassType) {
        this.glassType = glassType;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "ServingAdvice{" +
                wine.getName() +
                " | temperature='" + temperature + '\'' +
                ", decantingMinutes=" + decantingMinutes +
                ", glassType=" + glassType +
                ", note='" + note + '\'' +
                '}';
    }
}