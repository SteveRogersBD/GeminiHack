package com.example.caloriechase;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowActivity;

import static org.junit.Assert.*;
import static org.robolectric.Shadows.shadowOf;

/**
 * Property-based tests for GetStartedFragment
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class GetStartedFragmentTest {

    private Context context;

    @Before
    public void setUp() {
        context = Robolectric.buildActivity(OnboardingActivity.class).create().get();
    }

    /**
     * Feature: onboarding-flow, Property 7: Get Started Button Navigation
     * Validates: Requirements 6.4, 6.5
     * 
     * For any click on the Get Started button, the app should navigate to MainActivity 
     * and mark onboarding as completed.
     */
    @Test
    public void testGetStartedButtonNavigation() {
        // Property: For any click on Get Started button, navigation and completion should occur
        
        // Run multiple iterations to verify the property holds
        for (int i = 0; i < 100; i++) {
            // Create a fresh OnboardingActivity for each iteration
            OnboardingActivity activity = Robolectric.buildActivity(OnboardingActivity.class)
                    .create()
                    .start()
                    .resume()
                    .get();
            
            // Clear onboarding preferences before test
            OnboardingPreferences prefs = new OnboardingPreferences(activity);
            prefs.setCompleted(false);
            
            // Create GetStartedFragment
            GetStartedFragment fragment = new GetStartedFragment();
            activity.getSupportFragmentManager()
                    .beginTransaction()
                    .add(android.R.id.content, fragment)
                    .commitNow();
            
            // Get the Get Started button
            View fragmentView = fragment.getView();
            assertNotNull("Fragment view should not be null", fragmentView);
            
            MaterialButton getStartedButton = fragmentView.findViewById(R.id.getStartedButton);
            assertNotNull("Get Started button should exist", getStartedButton);
            
            // Click the button
            getStartedButton.performClick();
            
            // Verify onboarding completion flag is set
            assertTrue("Onboarding should be marked as completed after button click", 
                    prefs.isCompleted());
            
            // Verify MainActivity intent was created
            ShadowActivity shadowActivity = shadowOf(activity);
            Intent nextIntent = shadowActivity.getNextStartedActivity();
            assertNotNull("MainActivity intent should be created", nextIntent);
            assertEquals("Intent should target MainActivity", 
                    MainActivity.class.getName(), 
                    nextIntent.getComponent().getClassName());
            
            // Verify activity is finishing
            assertTrue("OnboardingActivity should be finishing", activity.isFinishing());
        }
    }

    /**
     * Additional test: Verify button click behavior is idempotent
     */
    @Test
    public void testGetStartedButtonIdempotence() {
        // Multiple clicks should not cause issues
        OnboardingActivity activity = Robolectric.buildActivity(OnboardingActivity.class)
                .create()
                .start()
                .resume()
                .get();
        
        OnboardingPreferences prefs = new OnboardingPreferences(activity);
        prefs.setCompleted(false);
        
        GetStartedFragment fragment = new GetStartedFragment();
        activity.getSupportFragmentManager()
                .beginTransaction()
                .add(android.R.id.content, fragment)
                .commitNow();
        
        View fragmentView = fragment.getView();
        MaterialButton getStartedButton = fragmentView.findViewById(R.id.getStartedButton);
        
        // Click multiple times
        getStartedButton.performClick();
        getStartedButton.performClick();
        getStartedButton.performClick();
        
        // Should still be completed (idempotent)
        assertTrue("Onboarding should remain completed", prefs.isCompleted());
    }
}
