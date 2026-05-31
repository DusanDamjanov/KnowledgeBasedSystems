package com.ftn.winerec.model;

import java.time.LocalDate;

public class CollectionBottle {
    private Long id;
    private User user;
    private Wine wine;
    private LocalDate purchaseDate;
    private LocalDate optimalFrom;
    private LocalDate optimalTo;
    private boolean opened;

    public CollectionBottle() {
    }

    public CollectionBottle(Long id, User user, Wine wine, LocalDate purchaseDate,
                            LocalDate optimalFrom, LocalDate optimalTo, boolean opened) {
        this.id = id;
        this.user = user;
        this.wine = wine;
        this.purchaseDate = purchaseDate;
        this.optimalFrom = optimalFrom;
        this.optimalTo = optimalTo;
        this.opened = opened;
    }

    public boolean isInOptimalPeriod(LocalDate date) {
        return !opened
                && optimalFrom != null
                && optimalTo != null
                && !date.isBefore(optimalFrom)
                && !date.isAfter(optimalTo);
    }

    public boolean startsOptimalPeriodWithinDays(LocalDate date, int days) {
        if (opened || optimalFrom == null) {
            return false;
        }

        LocalDate limitDate = date.plusDays(days);
        return !optimalFrom.isBefore(date) && !optimalFrom.isAfter(limitDate);
    }

    public boolean isPastOptimalPeriodByMoreThanDays(LocalDate date, int days) {
        if (opened || optimalTo == null) {
            return false;
        }

        return optimalTo.plusDays(days).isBefore(date);
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Wine getWine() {
        return wine;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public LocalDate getOptimalFrom() {
        return optimalFrom;
    }

    public LocalDate getOptimalTo() {
        return optimalTo;
    }

    public boolean isOpened() {
        return opened;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setWine(Wine wine) {
        this.wine = wine;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public void setOptimalFrom(LocalDate optimalFrom) {
        this.optimalFrom = optimalFrom;
    }

    public void setOptimalTo(LocalDate optimalTo) {
        this.optimalTo = optimalTo;
    }

    public void setOpened(boolean opened) {
        this.opened = opened;
    }
}
