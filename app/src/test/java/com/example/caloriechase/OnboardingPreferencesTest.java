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
 * Unit tests for OnboardingPreferences
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class OnboardingPreferencesTest {

    private Context context;
    private OnboardingPreferences onboardingPreferences;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();
        
        // Clear SharedPreferences before each test
        SharedPreferences prefs = context.getSharedPreferences("CalorieChasePrefs", Context.MODE_PRIVATE);
        prefs.edit().clear().commit();
        
        onboardingPreferences = new OnboardingPreferences(context);
    }

    /**
     * Test initial state returns false
     * Requirements: 9.2, 9.4
     */
    @Test
    public void testInitialStateReturnsFalse() {
        // When OnboardingPreferences is first created with cleared preferences
        // Then isCompleted() should return false
        assertFalse("Initial state should be false", onboardingPreferences.isCompleted());
    }

    /**
     * Test setting completed to true persists correctly
     * Requirements: 9.2, 9.4
     */
    @Test
    public void testSettingCompletedToPersistsCorrectly() {
        // Given initial state is false
        assertFalse("Initial state should be false", onboardingPreferences.isCompleted());
        
        // When we set completed to true
        onboardingPreferences.setCompleted(true);
        
        // Then isCompleted() should return true
        assertTrue("Completed should be true after setting", onboardingPreferences.isCompleted());
    }

    /**
     * Test reading after writing returns correct value
     * Requirements: 9.2, 9.4
     */
    @Test
    public void testReadingAfterWritingReturnsCorrectValue() {
        // Write true
        onboardingPreferences.setCompleted(true);
        
        // Read and verify
        assertTrue("Should read true after writing true", onboardingPreferences.isCompleted());
        
        // Write false
        onboardingPreferences.setCompleted(false);
        
        // Read and verify
        assertFalse("Should read false after writing false", onboardingPreferences.isCompleted());
        
        // Write true again
        onboardingPreferences.setCompleted(true);
        
        // Read and verify
        assertTrue("Should read true after writing true again", onboardingPreferences.isCompleted());
    }

    /**
     * Additional test: Verify persistence across instances
     */
    @Test
    public void testPersistenceAcrossInstances() {
        // Set completed to true with first instance
        onboardingPreferences.setCompleted(true);
        
        // Create a new instance
        OnboardingPreferences newInstance = new OnboardingPreferences(context);
        
        // Verify the value persists
        assertTrue("Value should persist across instances", newInstance.isCompleted());
    }

    /**
     * Additional test: Verify default value when key doesn't exist
     */
    @Test
    public void testDefaultValueWhenKeyDoesNotExist() {
        // Clear preferences to ensure key doesn't exist
        SharedPreferences prefs = context.getSharedPreferences("CalorieChasePrefs", Context.MODE_PRIVATE);
        prefs.edit().clear().commit();
        
        // Create new instance
        OnboardingPreferences newPrefs = new OnboardingPreferences(context);
        
        // Verify default value is false
        assertFalse("Default value should be false when key doesn't exist", newPrefs.isCompleted());
    }

    /**
     * Additional test: Verify multiple writes don't corrupt state
     */
    @Test
    public void testMultipleWritesDontCorruptState() {
        // Perform multiple writes
        for (int i = 0; i < 10; i++) {
            onboardingPreferences.setCompleted(true);
            assertTrue("Should be true after write " + i, onboardingPreferences.isCompleted());
        }
        
        // Verify final state
        assertTrue("Final state should be true", onboardingPreferences.isCompleted());
    }

    /**
     * Additional test: Verify toggling between true and false
     */
    @Test
    public void testTogglingBetweenTrueAndFalse() {
        // Toggle multiple times
        for (int i = 0; i < 5; i++) {
            onboardingPreferences.setCompleted(true);
            assertTrue("Should be true", onboardingPreferences.isCompleted());
            
            onboardingPreferences.setCompleted(false);
            assertFalse("Should be false", onboardingPreferences.isCompleted());
        }
    }

    /**
     * Additional test: Verify SharedPreferences key is correct
     */
    @Test
    public void testSharedPreferencesKeyIsCorrect() {
        // Set completed to true
        onboardingPreferences.setCompleted(true);
        
        // Directly check SharedPreferences
        SharedPreferences prefs = context.getSharedPreferences("CalorieChasePrefs", Context.MODE_PRIVATE);
        boolean rawValue = prefs.getBoolean("onboarding_completed", false);
        
        assertTrue("SharedPreferences should contain the correct key and value", rawValue);
    }

    /**
     * Additional test: Verify SharedPreferences name is correct
     */
    @Test
    public void testSharedPreferencesNameIsCorrect() {
        // Set completed to true
        onboardingPreferences.setCompleted(true);
        
        // Access with correct name
        SharedPreferences correctPrefs = context.getSharedPreferences("CalorieChasePrefs", Context.MODE_PRIVATE);
        assertTrue("Should be accessible with correct prefs name", 
                correctPrefs.getBoolean("onboarding_completed", false));
        
        // Access with wrong name should not find the value
        SharedPreferences wrongPrefs = context.getSharedPreferences("WrongPrefsName", Context.MODE_PRIVATE);
        assertFalse("Should not be accessible with wrong prefs name", 
                wrongPrefs.getBoolean("onboarding_completed", false));
    }
}
