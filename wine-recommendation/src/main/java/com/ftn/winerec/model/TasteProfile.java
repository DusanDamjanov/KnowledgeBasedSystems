package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.*;

public class TasteProfile {
    private User user;
    private SweetnessPreference sweetness; // filled by rule R1
    private BodyPreference body;           // filled by rule R2
    private StyleCategory style;         // filled by rule R4 (chaining)
    private TanninPreference tannins;
    private AcidityPreference acidity;

    public TasteProfile() {}

    public TasteProfile(User user) {
        this.user = user;
    }

    public TanninPreference getTannins() {
        return tannins;
    }

    public void setTannins(TanninPreference tannins) {
        this.tannins = tannins;
    }

    public AcidityPreference getAcidity() {
        return acidity;
    }

    public void setAcidity(AcidityPreference acidity) {
        this.acidity = acidity;
    }



    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public SweetnessPreference getSweetness() { return sweetness; }
    public void setSweetness(SweetnessPreference sweetness) { this.sweetness = sweetness; }

    public BodyPreference getBody() { return body; }
    public void setBody(BodyPreference body) { this.body = body; }

    public StyleCategory getStyle() { return style; }
    public void setStyle(StyleCategory style) { this.style = style; }

    @Override
    public String toString() {
        return "TasteProfile{" + user.getName() + ": sweetness=" + sweetness
                + ", body=" + body + ", style=" + style + "}";
    }
}
