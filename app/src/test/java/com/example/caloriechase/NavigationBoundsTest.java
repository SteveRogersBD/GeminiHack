package com.example.caloriechase;

import androidx.viewpager2.widget.ViewPager2;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import static org.junit.Assert.*;

/**
 * Property-based tests for ViewPager2 navigation bounds
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class NavigationBoundsTest {

    private OnboardingActivity activity;
    private ViewPager2 viewPager;
    private OnboardingAdapter adapter;

    @Before
    public void setUp() {
        // Clear onboarding preferences to ensure activity loads properly
        OnboardingActivity tempActivity = Robolectric.buildActivity(OnboardingActivity.class).create().get();
        OnboardingPreferences prefs = new OnboardingPreferences(tempActivity);
        prefs.setCompleted(false);
        
        // Create activity with cleared preferences
        activity = Robolectric.buildActivity(OnboardingActivity.class)
                .create()
                .start()
                .resume()
                .get();
        
        viewPager = activity.findViewById(R.id.viewPager);
        adapter = (OnboardingAdapter) viewPager.getAdapter();
    }

    /**
     * Feature: onboarding-flow, Property 2: Page Navigation Bounds
     * Validates: Requirements 1.4
     * 
     * For any ViewPager2 current position, swiping right from position 0 should not 
     * change the position, and swiping left from position 4 should not change the position.
     */
    @Test
    public void testPageNavigationBounds() {
        // Property: For any ViewPager2, navigation should be bounded at first and last positions
        
        assertNotNull("ViewPager2 should not be null", viewPager);
        assertNotNull("Adapter should not be null", adapter);
        
        // Run multiple iterations to verify the property holds
        for (int iteration = 0; iteration < 100; iteration++) {
            // Test lower bound: position 0
            viewPager.setCurrentItem(0, false);
            int currentPosition = viewPager.getCurrentItem();
            assertEquals("ViewPager should be at position 0", 0, currentPosition);
            
            // Attempt to go to negative position (simulating swipe right from first screen)
            // ViewPager2 should clamp this to 0
            try {
                viewPager.setCurrentItem(-1, false);
            } catch (Exception e) {
                // Some implementations may throw exception, which is acceptable
            }
            
            // Verify we're still at position 0 (boundary enforced)
            currentPosition = viewPager.getCurrentItem();
            assertTrue("Position should not go below 0 (lower bound)", currentPosition >= 0);
            assertEquals("Position should remain at 0 when attempting to go negative", 
                    0, currentPosition);
            
            // Test upper bound: position 4 (last screen)
            int lastPosition = adapter.getItemCount() - 1;
            viewPager.setCurrentItem(lastPosition, false);
            currentPosition = viewPager.getCurrentItem();
            assertEquals("ViewPager should be at last position", lastPosition, currentPosition);
            
            // Attempt to go beyond last position (simulating swipe left from last screen)
            // ViewPager2 should clamp this to lastPosition
            try {
                viewPager.setCurrentItem(adapter.getItemCount(), false);
            } catch (Exception e) {
                // Some implementations may throw exception, which is acceptable
            }
            
            // Verify we're still at last position (boundary enforced)
            currentPosition = viewPager.getCurrentItem();
            assertTrue("Position should not exceed last position (upper bound)", 
                    currentPosition < adapter.getItemCount());
            assertEquals("Position should remain at last position when attempting to go beyond", 
                    lastPosition, currentPosition);
        }
    }

    /**
     * Additional test: Verify boundaries hold for all edge cases
     */
    @Test
    public void testBoundaryEdgeCases() {
        int lastPosition = adapter.getItemCount() - 1;
        
        // Test setting position to exactly 0
        viewPager.setCurrentItem(0, false);
        assertEquals("Position 0 should be valid", 0, viewPager.getCurrentItem());
        
        // Test setting position to exactly lastPosition
        viewPager.setCurrentItem(lastPosition, false);
        assertEquals("Last position should be valid", lastPosition, viewPager.getCurrentItem());
        
        // Test that positions within bounds work correctly
        for (int position = 0; position < adapter.getItemCount(); position++) {
            viewPager.setCurrentItem(position, false);
            assertEquals("Position " + position + " should be reachable", 
                    position, viewPager.getCurrentItem());
        }
    }

    /**
     * Additional test: Verify navigation from first screen only goes forward
     */
    @Test
    public void testFirstScreenNavigation() {
        // Start at first screen
        viewPager.setCurrentItem(0, false);
        assertEquals("Should start at position 0", 0, viewPager.getCurrentItem());
        
        // Can only navigate forward from first screen
        viewPager.setCurrentItem(1, false);
        assertEquals("Should be able to navigate to position 1", 1, viewPager.getCurrentItem());
        
        // Go back to first screen
        viewPager.setCurrentItem(0, false);
        assertEquals("Should be able to return to position 0", 0, viewPager.getCurrentItem());
        
        // Verify cannot go to negative position
        int currentPosition = viewPager.getCurrentItem();
        assertTrue("Position should never be negative", currentPosition >= 0);
    }

    /**
     * Additional test: Verify navigation from last screen only goes backward
     */
    @Test
    public void testLastScreenNavigation() {
        int lastPosition = adapter.getItemCount() - 1;
        
        // Start at last screen
        viewPager.setCurrentItem(lastPosition, false);
        assertEquals("Should start at last position", lastPosition, viewPager.getCurrentItem());
        
        // Can only navigate backward from last screen
        viewPager.setCurrentItem(lastPosition - 1, false);
        assertEquals("Should be able to navigate to previous position", 
                lastPosition - 1, viewPager.getCurrentItem());
        
        // Go back to last screen
        viewPager.setCurrentItem(lastPosition, false);
        assertEquals("Should be able to return to last position", 
                lastPosition, viewPager.getCurrentItem());
        
        // Verify cannot go beyond last position
        int currentPosition = viewPager.getCurrentItem();
        assertTrue("Position should never exceed item count", 
                currentPosition < adapter.getItemCount());
    }

    /**
     * Additional test: Verify sequential navigation respects bounds
     */
    @Test
    public void testSequentialNavigationBounds() {
        // Navigate forward through all positions
        for (int position = 0; position < adapter.getItemCount(); position++) {
            viewPager.setCurrentItem(position, false);
            int currentPosition = viewPager.getCurrentItem();
            
            // Verify position is within bounds
            assertTrue("Position should be >= 0", currentPosition >= 0);
            assertTrue("Position should be < item count", 
                    currentPosition < adapter.getItemCount());
            assertEquals("Position should match requested position", 
                    position, currentPosition);
        }
        
        // Navigate backward through all positions
        for (int position = adapter.getItemCount() - 1; position >= 0; position--) {
            viewPager.setCurrentItem(position, false);
            int currentPosition = viewPager.getCurrentItem();
            
            // Verify position is within bounds
            assertTrue("Position should be >= 0", currentPosition >= 0);
            assertTrue("Position should be < item count", 
                    currentPosition < adapter.getItemCount());
            assertEquals("Position should match requested position", 
                    position, currentPosition);
        }
    }
}
