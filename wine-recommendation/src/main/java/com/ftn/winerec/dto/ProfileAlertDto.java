package com.ftn.winerec.dto;

public class ProfileAlertDto {
    private String type;
    private String priority;
    private String message;

    public ProfileAlertDto() {}

    public ProfileAlertDto(String type, String priority, String message) {
        this.type = type;
        this.priority = priority;
        this.message = message;
    }

    public String getType()     { return type; }
    public String getPriority() { return priority; }
    public String getMessage()  { return message; }
}
