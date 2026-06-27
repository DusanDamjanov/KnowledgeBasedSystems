package com.ftn.winerec.entity;

import javax.persistence.*;

@Entity
@Table(name = "saved_ratings",
       uniqueConstraints = @UniqueConstraint(columnNames = {"app_user_id", "wine_name"}))
public class SavedRating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_user_id", nullable = false)
    private AppUser appUser;

    @Column(name = "wine_name", nullable = false, length = 128)
    private String wineName;

    private int score; // 1–10

    public Long getId()                  { return id; }
    public AppUser getAppUser()          { return appUser; }
    public void setAppUser(AppUser v)    { this.appUser = v; }
    public String getWineName()          { return wineName; }
    public void setWineName(String v)    { this.wineName = v; }
    public int getScore()                { return score; }
    public void setScore(int v)          { this.score = v; }
}
