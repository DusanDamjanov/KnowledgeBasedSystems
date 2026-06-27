package com.ftn.winerec.entity;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "saved_bottles")
public class SavedBottle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_user_id", nullable = false)
    private AppUser appUser;

    @Column(nullable = false, length = 128)
    private String wineName;

    private LocalDate purchaseDate;
    private LocalDate optimalFrom;
    private LocalDate optimalTo;
    private boolean opened = false;

    public Long getId()                     { return id; }
    public AppUser getAppUser()             { return appUser; }
    public void setAppUser(AppUser v)       { this.appUser = v; }
    public String getWineName()             { return wineName; }
    public void setWineName(String v)       { this.wineName = v; }
    public LocalDate getPurchaseDate()      { return purchaseDate; }
    public void setPurchaseDate(LocalDate v){ this.purchaseDate = v; }
    public LocalDate getOptimalFrom()       { return optimalFrom; }
    public void setOptimalFrom(LocalDate v) { this.optimalFrom = v; }
    public LocalDate getOptimalTo()         { return optimalTo; }
    public void setOptimalTo(LocalDate v)   { this.optimalTo = v; }
    public boolean isOpened()               { return opened; }
    public void setOpened(boolean v)        { this.opened = v; }
}
