package com.ftn.winerec.dto;

public class UserProfileDto {
    private Long id;
    private String username;
    private String email;
    private int age;
    private String experience;

    public UserProfileDto() {}

    public UserProfileDto(Long id, String username, String email, int age, String experience) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.age = age;
        this.experience = experience;
    }

    public Long getId()                 { return id; }
    public String getUsername()         { return username; }
    public String getEmail()            { return email; }
    public int getAge()                 { return age; }
    public void setAge(int v)           { this.age = v; }
    public String getExperience()       { return experience; }
    public void setExperience(String v) { this.experience = v; }
}
