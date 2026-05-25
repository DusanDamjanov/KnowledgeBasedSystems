package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.Sweetness;
import com.ftn.winerec.model.enums.Style;
import com.ftn.winerec.model.enums.Body;

public class TasteProfile {
    private User user;
    private Sweetness sweetness; // filled by rule R1
    private Body body;           // filled by rule R2
    private Style style;         // filled by rule R4 (chaining)

    public TasteProfile() {}

    public TasteProfile(User user) {
        this.user = user;
    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Sweetness getSweetness() { return sweetness; }
    public void setSweetness(Sweetness sweetness) { this.sweetness = sweetness; }

    public Body getBody() { return body; }
    public void setBody(Body body) { this.body = body; }

    public Style getStyle() { return style; }
    public void setStyle(Style style) { this.style = style; }

    @Override
    public String toString() {
        return "TasteProfile{" + user.getName() + ": sweetness=" + sweetness
                + ", body=" + body + ", style=" + style + "}";
    }
}
