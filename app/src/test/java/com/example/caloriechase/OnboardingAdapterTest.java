package com.example.caloriechase;

import androidx.fragment.app.FragmentActivity;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import static org.junit.Assert.*;

/**
 * Property-based tests for OnboardingAdapter
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class OnboardingAdapterTest {

    private OnboardingAdapter adapter;
    private FragmentActivity activity;

    @Before
    public void setUp() {
        activity = Robolectric.buildActivity(FragmentActivity.class).create().get();
        adapter = new OnboardingAdapter(activity);
    }

    /**
     * Feature: onboarding-flow, Property 1: ViewPager2 Screen Count Invariant
     * Validates: Requirements 1.5
     * 
     * For any instance of OnboardingActivity, the ViewPager2 adapter should always 
     * return exactly 5 as the item count.
     */
    @Test
    public void testScreenCountInvariant() {
        // Property: For any OnboardingAdapter instance, getItemCount() must return 5
        
        // Run multiple iterations to verify the invariant holds
        for (int i = 0; i < 100; i++) {
            // Create a new adapter instance
            OnboardingAdapter testAdapter = new OnboardingAdapter(activity);
            
            // Verify the screen count is always 5
            assertEquals("Screen count must always be 5", 5, testAdapter.getItemCount());
        }
    }

    /**
     * Additional test: Verify the adapter's item count is consistent
     */
    @Test
    public void testItemCountConsistency() {
        // The item count should be consistent across multiple calls
        int firstCount = adapter.getItemCount();
        
        for (int i = 0; i < 100; i++) {
            assertEquals("Item count should be consistent", firstCount, adapter.getItemCount());
        }
    }

    /**
     * Feature: onboarding-flow, Property 5: Fragment Position Mapping
     * Validates: Requirements 1.1, 2.1, 3.1, 4.1, 5.1, 6.1
     * 
     * For any valid position (0-4) passed to the adapter's createFragment method, 
     * the returned fragment should match the expected screen type for that position.
     */
    @Test
    public void testFragmentPositionMapping() {
        // Property: For any valid position, createFragment returns the correct fragment type
        
        // Run multiple iterations to verify the property holds
        for (int iteration = 0; iteration < 100; iteration++) {
            // Test all valid positions (0-4)
            for (int position = 0; position < 5; position++) {
                androidx.fragment.app.Fragment fragment = adapter.createFragment(position);
                
                // Verify the correct fragment type is returned for each position
                switch (position) {
                    case 0:
                        assertTrue("Position 0 must return WelcomeFragment", 
                                fragment instanceof WelcomeFragment);
                        break;
                    case 1:
                        assertTrue("Position 1 must return TreasureFragment", 
                                fragment instanceof TreasureFragment);
                        break;
                    case 2:
                        assertTrue("Position 2 must return ProgressFragment", 
                                fragment instanceof ProgressFragment);
                        break;
                    case 3:
                        assertTrue("Position 3 must return AIFragment", 
                                fragment instanceof AIFragment);
                        break;
                    case 4:
                        assertTrue("Position 4 must return GetStartedFragment", 
                                fragment instanceof GetStartedFragment);
                        break;
                }
            }
        }
    }

    /**
     * Unit Test: Verify getItemCount returns 5
     * Requirements: 1.5
     */
    @Test
    public void testGetItemCountReturns5() {
        assertEquals("getItemCount must return 5", 5, adapter.getItemCount());
    }

    /**
     * Unit Test: Verify createFragment returns correct fragment type for each position
     * Requirements: 1.1, 2.1, 3.1, 4.1, 5.1, 6.1
     */
    @Test
    public void testCreateFragmentReturnsCorrectTypes() {
        // Position 0: WelcomeFragment
        assertTrue("Position 0 should return WelcomeFragment", 
                adapter.createFragment(0) instanceof WelcomeFragment);
        
        // Position 1: TreasureFragment
        assertTrue("Position 1 should return TreasureFragment", 
                adapter.createFragment(1) instanceof TreasureFragment);
        
        // Position 2: ProgressFragment
        assertTrue("Position 2 should return ProgressFragment", 
                adapter.createFragment(2) instanceof ProgressFragment);
        
        // Position 3: AIFragment
        assertTrue("Position 3 should return AIFragment", 
                adapter.createFragment(3) instanceof AIFragment);
        
        // Position 4: GetStartedFragment
        assertTrue("Position 4 should return GetStartedFragment", 
                adapter.createFragment(4) instanceof GetStartedFragment);
    }

    /**
     * Unit Test: Verify createFragment with invalid position throws exception (edge case)
     * Requirements: 1.5
     */
    @Test(expected = IllegalArgumentException.class)
    public void testCreateFragmentWithInvalidPositionNegative() {
        adapter.createFragment(-1);
    }

    /**
     * Unit Test: Verify createFragment with invalid position throws exception (edge case)
     * Requirements: 1.5
     */
    @Test(expected = IllegalArgumentException.class)
    public void testCreateFragmentWithInvalidPositionTooHigh() {
        adapter.createFragment(5);
    }
}
