package com.example.caloriechase;

import android.content.Context;
import android.content.SharedPreferences;

public class OnboardingPreferences {
    private static final String PREFS_NAME = "CalorieChasePrefs";
    private static final String KEY_ONBOARDING_COMPLETED = "onboarding_completed";
    
    private final SharedPreferences prefs;

    public OnboardingPreferences(Context context) {
        this.prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public boolean isCompleted() {
        return prefs.getBoolean(KEY_ONBOARDING_COMPLETED, false);
    }

    public void setCompleted(boolean completed) {
        prefs.edit().putBoolean(KEY_ONBOARDING_COMPLETED, completed).apply();
    }
}
