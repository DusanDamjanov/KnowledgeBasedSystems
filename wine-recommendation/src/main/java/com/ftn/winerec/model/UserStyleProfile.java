package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.StyleCategory;

public class UserStyleProfile {

    private User user;
    private StyleCategory style;
    private String explanation;

    public UserStyleProfile() {
    }

    public UserStyleProfile(User user, StyleCategory style, String explanation) {
        this.user = user;
        this.style = style;
        this.explanation = explanation;
    }

    public User getUser() {
        return user;
    }

    public StyleCategory getStyle() {
        return style;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setStyle(StyleCategory style) {
        this.style = style;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
}
