package com.ftn.winerec.dto;

public class RegisterRequestDto {
    private String username;
    private String password;
    private String email;
    private int age = 30;
    private String experience = "intermediate";

    public String getUsername()         { return username; }
    public void setUsername(String v)   { this.username = v; }
    public String getPassword()         { return password; }
    public void setPassword(String v)   { this.password = v; }
    public String getEmail()            { return email; }
    public void setEmail(String v)      { this.email = v; }
    public int getAge()                 { return age; }
    public void setAge(int v)           { this.age = v; }
    public String getExperience()       { return experience; }
    public void setExperience(String v) { this.experience = v; }
}
