package com.ftn.winerec.dto;

public class ServingAdviceDto {
    private String temperature;
    private int decantingMinutes;
    private String glassType;
    private String note;

    public ServingAdviceDto(String temperature, int decantingMinutes, String glassType, String note) {
        this.temperature = temperature;
        this.decantingMinutes = decantingMinutes;
        this.glassType = glassType;
        this.note = note;
    }

    public String getTemperature() { return temperature; }
    public int getDecantingMinutes() { return decantingMinutes; }
    public String getGlassType() { return glassType; }
    public String getNote() { return note; }
}
