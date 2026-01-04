package com.example.caloriechase;

import android.content.Context;
import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.action.ViewActions;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.swipeLeft;
import static androidx.test.espresso.action.ViewActions.swipeRight;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Integration test for the full onboarding flow.
 * Tests the complete user journey from first launch through onboarding completion.
 * 
 * Validates: Requirements 9.1, 9.3, 1.2, 1.3, 6.4
 */
@RunWith(AndroidJUnit4.class)
public class OnboardingFlowIntegrationTest {
    
    private Context context;
    private OnboardingPreferences prefs;
    
    @Before
    public void setUp() {
        context = ApplicationProvider.getApplicationContext();
        prefs = new OnboardingPreferences(context);
        
        // Clear onboarding completion flag before each test
        prefs.setCompleted(false);
    }
    
    @After
    public void tearDown() {
        // Clean up after tests
        prefs.setCompleted(false);
    }
    
    /**
     * Test: Launching app with cleared SharedPreferences shows OnboardingActivity
     * Validates: Requirements 9.1, 9.3
     */
    @Test
    public void testFirstLaunchShowsOnboarding() {
        // Given: SharedPreferences is cleared (done in setUp)
        assertFalse("Onboarding should not be completed initially", prefs.isCompleted());
        
        // When: MainActivity is launched
        Intent intent = new Intent(context, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        ActivityScenario<MainActivity> scenario = ActivityScenario.launch(intent);
        
        // Then: OnboardingActivity should be displayed (MainActivity redirects to it)
        // We verify this by checking that MainActivity finishes and OnboardingActivity starts
        scenario.onActivity(activity -> {
            assertTrue("MainActivity should finish when onboarding not completed", 
                    activity.isFinishing());
        });
        
        scenario.close();
    }
    
    /**
     * Test: Swiping through all 5 screens
     * Validates: Requirements 1.2, 1.3
     */
    @Test
    public void testSwipingThroughAllScreens() {
        // Given: OnboardingActivity is launched
        Intent intent = new Intent(context, OnboardingActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        ActivityScenario<OnboardingActivity> scenario = ActivityScenario.launch(intent);
        
        // Wait for activity to be ready
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // When: User swipes left through all screens
        // Screen 1 (Welcome) -> Screen 2 (Treasure)
        onView(withId(R.id.viewPager)).perform(swipeLeft());
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Screen 2 (Treasure) -> Screen 3 (Progress)
        onView(withId(R.id.viewPager)).perform(swipeLeft());
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Screen 3 (Progress) -> Screen 4 (AI)
        onView(withId(R.id.viewPager)).perform(swipeLeft());
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Screen 4 (AI) -> Screen 5 (Get Started)
        onView(withId(R.id.viewPager)).perform(swipeLeft());
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Then: Get Started button should be visible on screen 5
        onView(withId(R.id.getStartedButton)).check(matches(isDisplayed()));
        
        // Test swiping back
        onView(withId(R.id.viewPager)).perform(swipeRight());
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Should be back on screen 4 (AI screen has ai_track image)
        onView(withId(R.id.aiTrackImage)).check(matches(isDisplayed()));
        
        scenario.close();
    }
    
    /**
     * Test: Clicking "Get Started" navigates to MainActivity
     * Validates: Requirements 6.4
     */
    @Test
    public void testGetStartedNavigatesToMainActivity() {
        // Given: OnboardingActivity is launched and user is on the last screen
        Intent intent = new Intent(context, OnboardingActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        ActivityScenario<OnboardingActivity> scenario = ActivityScenario.launch(intent);
        
        // Wait for activity to be ready
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Navigate to last screen
        onView(withId(R.id.viewPager)).perform(swipeLeft());
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        onView(withId(R.id.viewPager)).perform(swipeLeft());
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        onView(withId(R.id.viewPager)).perform(swipeLeft());
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        onView(withId(R.id.viewPager)).perform(swipeLeft());
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // When: User clicks "Get Started" button
        onView(withId(R.id.getStartedButton)).perform(click());
        
        // Wait for navigation
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Then: Onboarding should be marked as completed
        assertTrue("Onboarding should be marked as completed after clicking Get Started", 
                prefs.isCompleted());
        
        // And: OnboardingActivity should finish
        scenario.onActivity(activity -> {
            assertTrue("OnboardingActivity should finish after Get Started is clicked", 
                    activity.isFinishing());
        });
        
        scenario.close();
    }
    
    /**
     * Test: Launching app after completion skips onboarding
     * Validates: Requirements 9.1, 9.3
     */
    @Test
    public void testSubsequentLaunchSkipsOnboarding() {
        // Given: Onboarding has been completed
        prefs.setCompleted(true);
        assertTrue("Onboarding should be marked as completed", prefs.isCompleted());
        
        // When: OnboardingActivity is launched
        Intent intent = new Intent(context, OnboardingActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        ActivityScenario<OnboardingActivity> scenario = ActivityScenario.launch(intent);
        
        // Wait for activity to process
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Then: OnboardingActivity should immediately finish and navigate to MainActivity
        scenario.onActivity(activity -> {
            assertTrue("OnboardingActivity should finish when onboarding is already completed", 
                    activity.isFinishing());
        });
        
        scenario.close();
    }
    
    /**
     * Test: Complete end-to-end flow from first launch to main app
     * Validates: Requirements 9.1, 9.3, 1.2, 1.3, 6.4
     */
    @Test
    public void testCompleteOnboardingFlow() {
        // Given: Fresh app installation (cleared SharedPreferences)
        assertFalse("Onboarding should not be completed initially", prefs.isCompleted());
        
        // When: OnboardingActivity is launched
        Intent intent = new Intent(context, OnboardingActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        ActivityScenario<OnboardingActivity> scenario = ActivityScenario.launch(intent);
        
        // Wait for activity to be ready
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // And: User swipes through all screens
        for (int i = 0; i < 4; i++) {
            onView(withId(R.id.viewPager)).perform(swipeLeft());
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        // And: User clicks "Get Started"
        onView(withId(R.id.getStartedButton)).perform(click());
        
        // Wait for navigation
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Then: Onboarding should be completed
        assertTrue("Onboarding should be completed after full flow", prefs.isCompleted());
        
        scenario.close();
        
        // And: Subsequent launch should skip onboarding
        Intent mainIntent = new Intent(context, MainActivity.class);
        mainIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        ActivityScenario<MainActivity> mainScenario = ActivityScenario.launch(mainIntent);
        
        // Wait for activity
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // MainActivity should not finish (should stay open)
        mainScenario.onActivity(activity -> {
            assertFalse("MainActivity should not finish when onboarding is completed", 
                    activity.isFinishing());
        });
        
        mainScenario.close();
    }
}
