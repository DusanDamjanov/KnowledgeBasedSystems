package com.ftn.winerec.model.events;

import com.ftn.winerec.model.User;
import com.ftn.winerec.model.Wine;

import java.time.LocalDateTime;

public class PriceUpdateEvent {
    private User user;
    private Wine wine;
    private String shopName;
    private double price;
    private LocalDateTime occurredAt;

    public PriceUpdateEvent() {
    }

    public PriceUpdateEvent(User user, Wine wine, String shopName, double price, LocalDateTime occurredAt) {
        this.user = user;
        this.wine = wine;
        this.shopName = shopName;
        this.price = price;
        this.occurredAt = occurredAt;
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

    public double getPrice() {
        return price;
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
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

    public void setPrice(double price) {
        this.price = price;
    }

    public void setOccurredAt(LocalDateTime occurredAt) {
        this.occurredAt = occurredAt;
    }

    @Override
    public String toString() {
        return "PriceUpdateEvent{" +
                "user=" + user.getName() +
                ", wine=" + wine.getName() +
                ", shop='" + shopName + '\'' +
                ", price=" + price +
                ", occurredAt=" + occurredAt +
                '}';
    }
}