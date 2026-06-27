package com.ftn.winerec.model.events;

import com.ftn.winerec.model.User;
import com.ftn.winerec.model.Wine;

import java.time.LocalDateTime;

public class RatingEvent {
    private User user;
    private Wine wine;
    private int score;
    private LocalDateTime occurredAt;

    public RatingEvent() {}

    public RatingEvent(User user, Wine wine, int score, LocalDateTime occurredAt) {
        this.user = user;
        this.wine = wine;
        this.score = score;
        this.occurredAt = occurredAt;
    }

    public User getUser()                       { return user; }
    public Wine getWine()                       { return wine; }
    public int getScore()                       { return score; }
    public LocalDateTime getOccurredAt()        { return occurredAt; }

    public void setUser(User user)              { this.user = user; }
    public void setWine(Wine wine)              { this.wine = wine; }
    public void setScore(int score)             { this.score = score; }
    public void setOccurredAt(LocalDateTime v)  { this.occurredAt = v; }

    @Override
    public String toString() {
        return "RatingEvent{user=" + (user != null ? user.getName() : "?")
                + ", wine=" + (wine != null ? wine.getName() : "?")
                + ", score=" + score + "}";
    }
}
