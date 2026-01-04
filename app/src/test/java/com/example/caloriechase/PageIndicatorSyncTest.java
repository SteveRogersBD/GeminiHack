package com.example.caloriechase;

import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import static org.junit.Assert.*;

/**
 * Property-based tests for page indicator synchronization
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class PageIndicatorSyncTest {

    private OnboardingActivity activity;
    private ViewPager2 viewPager;
    private TabLayout pageIndicator;

    @Before
    public void setUp() {
        // Clear onboarding preferences to ensure activity loads properly
        activity = Robolectric.buildActivity(OnboardingActivity.class).create().get();
        OnboardingPreferences prefs = new OnboardingPreferences(activity);
        prefs.setCompleted(false);
        
        // Recreate activity with cleared preferences
        activity = Robolectric.buildActivity(OnboardingActivity.class)
                .create()
                .start()
                .resume()
                .get();
        
        viewPager = activity.findViewById(R.id.viewPager);
        pageIndicator = activity.findViewById(R.id.pageIndicator);
    }

    /**
     * Feature: onboarding-flow, Property 6: Page Indicator Synchronization
     * Validates: Requirements 7.1, 7.2
     * 
     * For any ViewPager2 page change, the page indicator should update to highlight 
     * the dot corresponding to the new current position.
     */
    @Test
    public void testPageIndicatorSynchronization() {
        // Property: For any page change from position A to position B,
        // the indicator should highlight dot at position B
        
        assertNotNull("ViewPager2 should not be null", viewPager);
        assertNotNull("TabLayout should not be null", pageIndicator);
        
        // Verify TabLayout has 5 tabs (one for each screen)
        assertEquals("TabLayout should have 5 tabs", 5, pageIndicator.getTabCount());
        
        // Run multiple iterations testing all possible page transitions
        for (int iteration = 0; iteration < 20; iteration++) {
            // Test transitions between all valid positions (0-4)
            for (int fromPosition = 0; fromPosition < 5; fromPosition++) {
                for (int toPosition = 0; toPosition < 5; toPosition++) {
                    // Set ViewPager2 to fromPosition
                    viewPager.setCurrentItem(fromPosition, false);
                    
                    // Verify indicator is at fromPosition
                    TabLayout.Tab selectedTab = pageIndicator.getSelectedTabPosition() >= 0 
                            ? pageIndicator.getTabAt(pageIndicator.getSelectedTabPosition()) 
                            : null;
                    
                    if (selectedTab != null) {
                        assertEquals("Indicator should be at fromPosition before transition",
                                fromPosition, pageIndicator.getSelectedTabPosition());
                    }
                    
                    // Transition to toPosition
                    viewPager.setCurrentItem(toPosition, false);
                    
                    // Verify indicator updated to toPosition
                    int selectedPosition = pageIndicator.getSelectedTabPosition();
                    assertEquals("Indicator should update to toPosition after transition",
                            toPosition, selectedPosition);
                    
                    // Verify the correct tab is selected
                    TabLayout.Tab currentTab = pageIndicator.getTabAt(toPosition);
                    assertNotNull("Tab at position " + toPosition + " should exist", currentTab);
                }
            }
        }
    }

    /**
     * Additional test: Verify indicator stays synchronized during sequential navigation
     */
    @Test
    public void testSequentialNavigationSync() {
        // Navigate forward through all pages
        for (int position = 0; position < 5; position++) {
            viewPager.setCurrentItem(position, false);
            assertEquals("Indicator should match ViewPager position during forward navigation",
                    position, pageIndicator.getSelectedTabPosition());
        }
        
        // Navigate backward through all pages
        for (int position = 4; position >= 0; position--) {
            viewPager.setCurrentItem(position, false);
            assertEquals("Indicator should match ViewPager position during backward navigation",
                    position, pageIndicator.getSelectedTabPosition());
        }
    }

    /**
     * Additional test: Verify indicator synchronization with random jumps
     */
    @Test
    public void testRandomJumpSync() {
        // Test random position jumps
        int[] randomPositions = {2, 0, 4, 1, 3, 0, 4, 2, 1, 3};
        
        for (int position : randomPositions) {
            viewPager.setCurrentItem(position, false);
            assertEquals("Indicator should match ViewPager position for random jump to " + position,
                    position, pageIndicator.getSelectedTabPosition());
        }
    }

    /**
     * Additional test: Verify all tabs exist and are properly configured
     */
    @Test
    public void testTabConfiguration() {
        // Verify we have exactly 5 tabs
        assertEquals("Should have 5 tabs for 5 screens", 5, pageIndicator.getTabCount());
        
        // Verify each tab exists
        for (int i = 0; i < 5; i++) {
            TabLayout.Tab tab = pageIndicator.getTabAt(i);
            assertNotNull("Tab at position " + i + " should exist", tab);
        }
    }
}
