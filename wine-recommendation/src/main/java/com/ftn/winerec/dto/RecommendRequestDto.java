package com.ftn.winerec.dto;

public class RecommendRequestDto {
    private String userName;
    private int age;
    private String experience;          // beginner / intermediate / advanced

    // Inicijalni upitnik — opcioni; ako su null, sistem zaključuje iz istorije ocjena
    private String sweetnessPreference; // DRY / SEMI_DRY / SWEET
    private String bodyPreference;      // LIGHT / MEDIUM / FULL
    private String tanninPreference;    // LOW / MEDIUM / HIGH
    private String acidityPreference;   // LOW / MEDIUM / HIGH

    private double budgetMin;
    private double budgetMax;
    private String occasion;            // GIFT / DINNER_FOR_TWO / CELEBRATION / CASUAL / INVESTMENT

    public String getUserName() { return userName; }
    public void setUserName(String v) { this.userName = v; }

    public int getAge() { return age; }
    public void setAge(int v) { this.age = v; }

    public String getExperience() { return experience; }
    public void setExperience(String v) { this.experience = v; }

    public String getSweetnessPreference() { return sweetnessPreference; }
    public void setSweetnessPreference(String v) { this.sweetnessPreference = v; }

    public String getBodyPreference() { return bodyPreference; }
    public void setBodyPreference(String v) { this.bodyPreference = v; }

    public String getTanninPreference() { return tanninPreference; }
    public void setTanninPreference(String v) { this.tanninPreference = v; }

    public String getAcidityPreference() { return acidityPreference; }
    public void setAcidityPreference(String v) { this.acidityPreference = v; }

    public double getBudgetMin() { return budgetMin; }
    public void setBudgetMin(double v) { this.budgetMin = v; }

    public double getBudgetMax() { return budgetMax; }
    public void setBudgetMax(double v) { this.budgetMax = v; }

    public String getOccasion() { return occasion; }
    public void setOccasion(String v) { this.occasion = v; }
}
