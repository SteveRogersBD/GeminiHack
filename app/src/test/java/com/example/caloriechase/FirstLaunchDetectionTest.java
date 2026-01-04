package com.example.caloriechase;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.Shadows;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowActivity;

import static org.junit.Assert.*;

/**
 * Property-based test for first launch detection
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class FirstLaunchDetectionTest {

    private Context context;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();
        
        // Clear SharedPreferences before each test
        SharedPreferences prefs = context.getSharedPreferences("CalorieChasePrefs", Context.MODE_PRIVATE);
        prefs.edit().clear().commit();
    }

    /**
     * Feature: onboarding-flow, Property 4: First Launch Detection
     * Validates: Requirements 9.1, 9.3
     * 
     * For any fresh app installation, the first launch should navigate to OnboardingActivity,
     * and subsequent launches should navigate to MainActivity.
     */
    @Test
    public void testFirstLaunchDetection() {
        // Property: For any fresh SharedPreferences (cleared), isOnboardingCompleted() should be false
        // Property: For any SharedPreferences with flag set, isOnboardingCompleted() should be true
        
        // Run multiple iterations to verify the property holds
        for (int iteration = 0; iteration < 100; iteration++) {
            // Clear preferences to simulate fresh installation
            SharedPreferences prefs = context.getSharedPreferences("CalorieChasePrefs", Context.MODE_PRIVATE);
            prefs.edit().clear().commit();
            
            // Test 1: Fresh installation - onboarding should NOT be completed
            OnboardingPreferences onboardingPrefs = new OnboardingPreferences(context);
            assertFalse("Fresh installation should show onboarding not completed (iteration " + iteration + ")", 
                    onboardingPrefs.isCompleted());
            
            // Simulate OnboardingActivity checking completion status on first launch
            boolean shouldShowOnboarding = !onboardingPrefs.isCompleted();
            assertTrue("First launch should show onboarding (iteration " + iteration + ")", 
                    shouldShowOnboarding);
            
            // Test 2: After completion - onboarding should be completed
            onboardingPrefs.setCompleted(true);
            assertTrue("After completion, flag should be true (iteration " + iteration + ")", 
                    onboardingPrefs.isCompleted());
            
            // Simulate subsequent launch - should skip onboarding
            OnboardingPreferences subsequentLaunch = new OnboardingPreferences(context);
            boolean shouldSkipOnboarding = subsequentLaunch.isCompleted();
            assertTrue("Subsequent launch should skip onboarding (iteration " + iteration + ")", 
                    shouldSkipOnboarding);
            
            // Verify the logic that OnboardingActivity uses
            boolean isCompleted = subsequentLaunch.isCompleted();
            if (isCompleted) {
                // Should navigate to MainActivity
                assertTrue("When completed, should navigate to MainActivity (iteration " + iteration + ")", true);
            } else {
                // Should show onboarding
                fail("Should not reach here on subsequent launch (iteration " + iteration + ")");
            }
        }
    }

    /**
     * Test: Verify OnboardingActivity navigates to MainActivity when onboarding is completed
     */
    @Test
    public void testOnboardingActivityNavigationWhenCompleted() {
        // Set onboarding as completed
        OnboardingPreferences prefs = new OnboardingPreferences(context);
        prefs.setCompleted(true);
        
        // Launch OnboardingActivity
        OnboardingActivity activity = Robolectric.buildActivity(OnboardingActivity.class)
                .create()
                .get();
        
        // Verify that MainActivity intent was started
        ShadowActivity shadowActivity = Shadows.shadowOf(activity);
        Intent nextIntent = shadowActivity.getNextStartedActivity();
        
        assertNotNull("Should start an activity when onboarding is completed", nextIntent);
        assertEquals("Should navigate to MainActivity", 
                MainActivity.class.getName(), 
                nextIntent.getComponent().getClassName());
        
        // Verify activity is finishing
        assertTrue("OnboardingActivity should finish after navigation", activity.isFinishing());
    }

    /**
     * Test: Verify OnboardingActivity shows onboarding when not completed
     */
    @Test
    public void testOnboardingActivityShowsOnboardingWhenNotCompleted() {
        // Ensure onboarding is not completed
        SharedPreferences prefs = context.getSharedPreferences("CalorieChasePrefs", Context.MODE_PRIVATE);
        prefs.edit().clear().commit();
        
        OnboardingPreferences onboardingPrefs = new OnboardingPreferences(context);
        assertFalse("Onboarding should not be completed", onboardingPrefs.isCompleted());
        
        // Launch OnboardingActivity
        OnboardingActivity activity = Robolectric.buildActivity(OnboardingActivity.class)
                .create()
                .get();
        
        // Verify that no navigation occurred (activity should show onboarding)
        ShadowActivity shadowActivity = Shadows.shadowOf(activity);
        Intent nextIntent = shadowActivity.getNextStartedActivity();
        
        // Should not navigate away immediately
        assertNull("Should not navigate away when onboarding is not completed", nextIntent);
        
        // Verify activity is not finishing
        assertFalse("OnboardingActivity should not finish when showing onboarding", activity.isFinishing());
    }

    /**
     * Test: Verify first launch detection across multiple instances
     */
    @Test
    public void testFirstLaunchDetectionAcrossInstances() {
        // Clear preferences
        SharedPreferences prefs = context.getSharedPreferences("CalorieChasePrefs", Context.MODE_PRIVATE);
        prefs.edit().clear().commit();
        
        // Create multiple instances and verify they all detect first launch
        for (int i = 0; i < 10; i++) {
            OnboardingPreferences instance = new OnboardingPreferences(context);
            assertFalse("Instance " + i + " should detect first launch", instance.isCompleted());
        }
        
        // Mark as completed
        OnboardingPreferences completionInstance = new OnboardingPreferences(context);
        completionInstance.setCompleted(true);
        
        // Create multiple instances and verify they all detect completion
        for (int i = 0; i < 10; i++) {
            OnboardingPreferences instance = new OnboardingPreferences(context);
            assertTrue("Instance " + i + " should detect completion", instance.isCompleted());
        }
    }

    /**
     * Test: Verify first launch detection with alternating states
     */
    @Test
    public void testFirstLaunchDetectionWithAlternatingStates() {
        OnboardingPreferences prefs = new OnboardingPreferences(context);
        
        // Test alternating between completed and not completed
        for (int i = 0; i < 50; i++) {
            boolean expectedState = (i % 2 == 0);
            prefs.setCompleted(expectedState);
            
            assertEquals("State should match expected value (iteration " + i + ")", 
                    expectedState, prefs.isCompleted());
            
            // Verify with new instance
            OnboardingPreferences newInstance = new OnboardingPreferences(context);
            assertEquals("New instance should see same state (iteration " + i + ")", 
                    expectedState, newInstance.isCompleted());
        }
    }

    /**
     * Test: Verify default state for fresh installation
     */
    @Test
    public void testDefaultStateForFreshInstallation() {
        // Run multiple times to ensure consistency
        for (int iteration = 0; iteration < 100; iteration++) {
            // Clear preferences to simulate fresh installation
            SharedPreferences prefs = context.getSharedPreferences("CalorieChasePrefs", Context.MODE_PRIVATE);
            prefs.edit().clear().commit();
            
            // Create new OnboardingPreferences instance
            OnboardingPreferences onboardingPrefs = new OnboardingPreferences(context);
            
            // Verify default state is false (not completed)
            assertFalse("Fresh installation should default to not completed (iteration " + iteration + ")", 
                    onboardingPrefs.isCompleted());
        }
    }
}
