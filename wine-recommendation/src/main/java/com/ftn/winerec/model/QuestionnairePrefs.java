package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.AcidityPreference;
import com.ftn.winerec.model.enums.BodyPreference;
import com.ftn.winerec.model.enums.SweetnessPreference;
import com.ftn.winerec.model.enums.TanninPreference;

public class QuestionnairePrefs {
    private User user;
    private BodyPreference bodyPref;
    private SweetnessPreference sweetnessPref;
    private TanninPreference tanninPref;
    private AcidityPreference acidityPref;

    public QuestionnairePrefs(User user, BodyPreference bodyPref,
                              SweetnessPreference sweetnessPref,
                              TanninPreference tanninPref,
                              AcidityPreference acidityPref) {
        this.user = user;
        this.bodyPref = bodyPref;
        this.sweetnessPref = sweetnessPref;
        this.tanninPref = tanninPref;
        this.acidityPref = acidityPref;
    }

    public User getUser()                    { return user; }
    public BodyPreference getBodyPref()      { return bodyPref; }
    public SweetnessPreference getSweetnessPref() { return sweetnessPref; }
    public TanninPreference getTanninPref()  { return tanninPref; }
    public AcidityPreference getAcidityPref() { return acidityPref; }
}
