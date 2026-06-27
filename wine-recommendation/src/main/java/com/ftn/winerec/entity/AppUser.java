package com.ftn.winerec.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "app_users")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 64)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(unique = true, length = 128)
    private String email;

    private int age = 30;

    @Column(length = 32)
    private String experience = "intermediate";

    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId()                  { return id; }
    public String getUsername()          { return username; }
    public void setUsername(String v)    { this.username = v; }
    public String getPassword()          { return password; }
    public void setPassword(String v)    { this.password = v; }
    public String getEmail()             { return email; }
    public void setEmail(String v)       { this.email = v; }
    public int getAge()                  { return age; }
    public void setAge(int v)            { this.age = v; }
    public String getExperience()        { return experience; }
    public void setExperience(String v)  { this.experience = v; }
    public LocalDateTime getCreatedAt()  { return createdAt; }
}
