package com.ftn.winerec.model;

import java.time.LocalDateTime;

public class PriceAlert {
    private User user;
    private Wine wine;
    private String shopName;
    private double oldPrice;
    private double newPrice;
    private double dropPercent;
    private LocalDateTime detectedAt;

    public PriceAlert() {
    }

    public PriceAlert(User user, Wine wine, String shopName,
                      double oldPrice, double newPrice,
                      double dropPercent, LocalDateTime detectedAt) {
        this.user = user;
        this.wine = wine;
        this.shopName = shopName;
        this.oldPrice = oldPrice;
        this.newPrice = newPrice;
        this.dropPercent = dropPercent;
        this.detectedAt = detectedAt;
    }

    public User getUser() {
        return user;
    }

    public Wine getWine() {
        return wine;
    }

    public String getShopName() {
        return shopName;
    }

    public double getOldPrice() {
        return oldPrice;
    }

    public double getNewPrice() {
        return newPrice;
    }

    public double getDropPercent() {
        return dropPercent;
    }

    public LocalDateTime getDetectedAt() {
        return detectedAt;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setWine(Wine wine) {
        this.wine = wine;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public void setOldPrice(double oldPrice) {
        this.oldPrice = oldPrice;
    }

    public void setNewPrice(double newPrice) {
        this.newPrice = newPrice;
    }

    public void setDropPercent(double dropPercent) {
        this.dropPercent = dropPercent;
    }

    public void setDetectedAt(LocalDateTime detectedAt) {
        this.detectedAt = detectedAt;
    }

    @Override
    public String toString() {
        return "PriceAlert{" +
                "user=" + user.getName() +
                ", wine=" + wine.getName() +
                ", shop='" + shopName + '\'' +
                ", oldPrice=" + oldPrice +
                ", newPrice=" + newPrice +
                ", dropPercent=" + Math.round(dropPercent) + "%" +
                ", detectedAt=" + detectedAt +
                '}';
    }
}