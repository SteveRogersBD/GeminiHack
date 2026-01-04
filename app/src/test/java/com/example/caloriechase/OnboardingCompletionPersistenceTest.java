package com.example.caloriechase;

import android.content.Context;
import android.content.SharedPreferences;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.*;

/**
 * Property-based test for onboarding completion persistence
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class OnboardingCompletionPersistenceTest {

    private Context context;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();
        
        // Clear SharedPreferences before each test
        SharedPreferences prefs = context.getSharedPreferences("CalorieChasePrefs", Context.MODE_PRIVATE);
        prefs.edit().clear().commit();
    }

    /**
     * Feature: onboarding-flow, Property 3: Onboarding Completion Persistence
     * Validates: Requirements 9.2
     * 
     * For any completion of the onboarding flow, querying SharedPreferences immediately 
     * after should return true for the onboarding_completed flag.
     */
    @Test
    public void testCompletionPersistence() {
        // Property: For any completion action, the completion flag should persist
        
        // Run multiple iterations to verify the property holds
        for (int iteration = 0; iteration < 100; iteration++) {
            // Clear preferences for this iteration
            SharedPreferences prefs = context.getSharedPreferences("CalorieChasePrefs", Context.MODE_PRIVATE);
            prefs.edit().clear().commit();
            
            // Create OnboardingPreferences instance
            OnboardingPreferences onboardingPrefs = new OnboardingPreferences(context);
            
            // Verify initial state is false
            assertFalse("Initial state should be false (iteration " + iteration + ")", 
                    onboardingPrefs.isCompleted());
            
            // Mark onboarding as completed
            onboardingPrefs.setCompleted(true);
            
            // Immediately query the completion status
            boolean isCompleted = onboardingPrefs.isCompleted();
            
            // Verify the flag persists
            assertTrue("Completion flag should persist immediately after setting (iteration " + iteration + ")", 
                    isCompleted);
            
            // Create a new instance to verify persistence across instances
            OnboardingPreferences newInstance = new OnboardingPreferences(context);
            assertTrue("Completion flag should persist across instances (iteration " + iteration + ")", 
                    newInstance.isCompleted());
            
            // Verify the underlying SharedPreferences has the correct value
            boolean rawValue = prefs.getBoolean("onboarding_completed", false);
            assertTrue("SharedPreferences should contain true value (iteration " + iteration + ")", 
                    rawValue);
        }
    }

    /**
     * Additional test: Verify persistence after setting to false
     */
    @Test
    public void testPersistenceWhenSetToFalse() {
        OnboardingPreferences prefs = new OnboardingPreferences(context);
        
        // Set to true first
        prefs.setCompleted(true);
        assertTrue("Should be true after setting", prefs.isCompleted());
        
        // Set to false
        prefs.setCompleted(false);
        assertFalse("Should be false after setting", prefs.isCompleted());
        
        // Verify persistence with new instance
        OnboardingPreferences newInstance = new OnboardingPreferences(context);
        assertFalse("False value should persist across instances", newInstance.isCompleted());
    }

    /**
     * Additional test: Verify persistence survives multiple reads
     */
    @Test
    public void testPersistenceSurvivesMultipleReads() {
        OnboardingPreferences prefs = new OnboardingPreferences(context);
        
        // Set completion to true
        prefs.setCompleted(true);
        
        // Read multiple times
        for (int i = 0; i < 100; i++) {
            assertTrue("Value should remain true after multiple reads (read " + i + ")", 
                    prefs.isCompleted());
        }
    }

    /**
     * Additional test: Verify persistence with multiple write operations
     */
    @Test
    public void testPersistenceWithMultipleWrites() {
        OnboardingPreferences prefs = new OnboardingPreferences(context);
        
        // Perform multiple write operations
        for (int i = 0; i < 50; i++) {
            prefs.setCompleted(true);
            assertTrue("Should be true after write " + i, prefs.isCompleted());
        }
        
        // Verify final state
        assertTrue("Final state should be true", prefs.isCompleted());
        
        // Verify with new instance
        OnboardingPreferences newInstance = new OnboardingPreferences(context);
        assertTrue("State should persist to new instance", newInstance.isCompleted());
    }

    /**
     * Additional test: Verify persistence across context instances
     */
    @Test
    public void testPersistenceAcrossContexts() {
        // Create first instance and set completion
        OnboardingPreferences prefs1 = new OnboardingPreferences(context);
        prefs1.setCompleted(true);
        
        // Create second instance with same context
        OnboardingPreferences prefs2 = new OnboardingPreferences(context);
        assertTrue("Completion should be visible to second instance", prefs2.isCompleted());
        
        // Create third instance
        OnboardingPreferences prefs3 = new OnboardingPreferences(context);
        assertTrue("Completion should be visible to third instance", prefs3.isCompleted());
    }
}
