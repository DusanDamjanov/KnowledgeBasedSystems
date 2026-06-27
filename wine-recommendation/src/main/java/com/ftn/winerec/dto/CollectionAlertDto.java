package com.ftn.winerec.dto;

public class CollectionAlertDto {
    private String wineName;
    private String alertType;  // DRINK_SOON / IN_OPTIMAL / PAST_OPTIMAL
    private String message;
    private String priority;   // LOW / MEDIUM / HIGH / CRITICAL

    public CollectionAlertDto(String wineName, String alertType, String message, String priority) {
        this.wineName = wineName;
        this.alertType = alertType;
        this.message = message;
        this.priority = priority;
    }

    public String getWineName() { return wineName; }
    public String getAlertType() { return alertType; }
    public String getMessage() { return message; }
    public String getPriority() { return priority; }
}
