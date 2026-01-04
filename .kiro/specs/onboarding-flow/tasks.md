# Implementation Plan: Onboarding Flow

## Overview

This implementation plan breaks down the onboarding flow feature into discrete coding tasks. Each task builds incrementally on previous work, starting with core infrastructure, then implementing individual screens, and finally wiring everything together with navigation and persistence logic.

## Tasks

- [x] 1. Create onboarding infrastructure and base components
  - Create OnboardingActivity.java with ViewPager2 setup
  - Create OnboardingAdapter.java extending FragmentStateAdapter
  - Create activity_onboarding.xml layout with ViewPager2 and page indicator
  - Add OnboardingActivity to AndroidManifest.xml
  - _Requirements: 1.1, 1.5_

- [x] 1.1 Write property test for screen count invariant
  - **Property 1: ViewPager2 Screen Count Invariant**
  - **Validates: Requirements 1.5**

- [x] 2. Implement Screen 1 (Welcome)
  - [x] 2.1 Create WelcomeFragment.java
    - Implement fragment with logo, runner image, and tagline
    - _Requirements: 2.1, 2.2, 2.3, 2.4, 2.5_
  
  - [x] 2.2 Create fragment_welcome.xml layout
    - Add CalorieChase logo TextView with neon_orange color
    - Add runner ImageView from drawable/runner
    - Add tagline TextView
    - Use dark background and centered layout
    - _Requirements: 2.1, 2.2, 2.3, 2.4, 2.5_

- [x] 3. Implement Screen 2 (Treasure Hunt)
  - [x] 3.1 Create TreasureFragment.java
    - Implement fragment with treasure image and heading
    - _Requirements: 3.1, 3.2, 3.3, 3.4_
  
  - [x] 3.2 Create fragment_treasure.xml layout
    - Add treasure ImageView from drawable/treasure
    - Add heading TextView with neon_green accent
    - Use dark background and centered layout
    - _Requirements: 3.1, 3.2, 3.3, 3.4_

- [x] 4. Implement Screen 3 (Track Progress)
  - [x] 4.1 Create ProgressFragment.java
    - Implement fragment with stats preview
    - _Requirements: 4.1, 4.2, 4.3, 4.4, 4.5_
  
  - [x] 4.2 Create fragment_progress.xml layout
    - Add step ImageView from drawable/step
    - Add heading TextView
    - Add preview of stat types with colored icons (steps, calories, distance)
    - Use neon blue, orange, and red accent colors
    - Use dark background and centered layout
    - _Requirements: 4.1, 4.2, 4.3, 4.4, 4.5_

- [x] 5. Implement Screen 4 (AI Support)
  - [x] 5.1 Create AIFragment.java
    - Implement fragment with AI track image and heading
    - _Requirements: 5.1, 5.2, 5.3, 5.4_
  
  - [x] 5.2 Create fragment_ai.xml layout
    - Add ai_track ImageView from drawable/ai_track
    - Add heading TextView
    - Use dark background and centered layout
    - _Requirements: 5.1, 5.2, 5.3, 5.4_

- [x] 6. Implement Screen 5 (Get Started)
  - [x] 6.1 Create GetStartedFragment.java
    - Implement fragment with full-screen background and button
    - Add click listener for Get Started button
    - _Requirements: 6.1, 6.2, 6.3, 6.4, 6.5_
  
  - [x] 6.2 Create fragment_get_started.xml layout
    - Add finish.jpg as full-screen background ImageView
    - Add dark overlay View with semi-transparent background (#AA000000)
    - Add Get Started MaterialButton with Widget.CalorieChase.Button.Orange style
    - _Requirements: 6.1, 6.2, 6.3, 6.4, 6.5_

- [x] 6.3 Write property test for Get Started button navigation
  - **Property 7: Get Started Button Navigation**
  - **Validates: Requirements 6.4, 6.5**

- [x] 7. Implement page indicator system
  - [x] 7.1 Add TabLayout to activity_onboarding.xml for page indicators
    - Configure TabLayout with 5 dots
    - Style dots with neon colors (active) and muted colors (inactive)
    - _Requirements: 7.1, 7.2, 7.3, 7.4_
  
  - [x] 7.2 Wire TabLayout to ViewPager2 in OnboardingActivity
    - Use TabLayoutMediator to sync ViewPager2 with TabLayout
    - Update indicator on page change
    - _Requirements: 7.1, 7.2, 7.3, 7.4_

- [x] 7.3 Write property test for page indicator synchronization
  - **Property 6: Page Indicator Synchronization**
  - **Validates: Requirements 7.1, 7.2**

- [x] 8. Implement ViewPager2 navigation and bounds
  - [x] 8.1 Configure ViewPager2 swipe behavior in OnboardingActivity
    - Enable left/right swipe navigation
    - Implement boundary checks (prevent swipe beyond first/last screen)
    - _Requirements: 1.2, 1.3, 1.4_

- [x] 8.2 Write property test for navigation bounds
  - **Property 2: Page Navigation Bounds**
  - **Validates: Requirements 1.4**

- [x] 9. Implement onboarding persistence with SharedPreferences
  - [x] 9.1 Create OnboardingPreferences.java utility class
    - Implement isCompleted() method
    - Implement setCompleted(boolean) method
    - Use SharedPreferences with key "onboarding_completed"
    - _Requirements: 9.2, 9.4_

- [x] 9.2 Write property test for completion persistence
  - **Property 3: Onboarding Completion Persistence**
  - **Validates: Requirements 9.2**

- [x] 9.3 Write unit tests for OnboardingPreferences
  - Test initial state returns false
  - Test setting completed to true persists correctly
  - Test reading after writing returns correct value
  - _Requirements: 9.2, 9.4_

- [x] 10. Implement first-time launch detection
  - [x] 10.1 Update OnboardingActivity to check completion status
    - Check SharedPreferences on activity creation
    - Navigate to MainActivity if onboarding already completed
    - _Requirements: 9.1, 9.3_
  
  - [x] 10.2 Update GetStartedFragment button click to mark completion
    - Call OnboardingPreferences.setCompleted(true)
    - Navigate to MainActivity
    - Finish OnboardingActivity
    - _Requirements: 9.2, 6.4_

- [x] 10.3 Write property test for first launch detection
  - **Property 4: First Launch Detection**
  - **Validates: Requirements 9.1, 9.3**

- [x] 11. Wire OnboardingAdapter to fragments
  - [x] 11.1 Implement createFragment() method in OnboardingAdapter
    - Return WelcomeFragment for position 0
    - Return TreasureFragment for position 1
    - Return ProgressFragment for position 2
    - Return AIFragment for position 3
    - Return GetStartedFragment for position 4
    - _Requirements: 1.1, 2.1, 3.1, 4.1, 5.1, 6.1_
  
  - [x] 11.2 Implement getItemCount() method
    - Return 5 (total number of screens)
    - _Requirements: 1.5_

- [x] 11.3 Write property test for fragment position mapping
  - **Property 5: Fragment Position Mapping**
  - **Validates: Requirements 1.1, 2.1, 3.1, 4.1, 5.1, 6.1**

- [x] 11.4 Write unit tests for OnboardingAdapter
  - Test getItemCount returns 5
  - Test createFragment returns correct fragment type for each position (0-4)
  - Test createFragment with invalid position (edge case)
  - _Requirements: 1.5_

- [x] 12. Update app launch flow to show onboarding
  - [x] 12.1 Create or update SplashActivity/launcher activity
    - Check OnboardingPreferences.isCompleted()
    - If false, launch OnboardingActivity
    - If true, launch MainActivity
    - _Requirements: 9.1, 9.3_

- [x] 13. Add accessibility support
  - [x] 13.1 Add content descriptions to all ImageViews
    - Add contentDescription for runner, treasure, step, ai_track images
    - Add contentDescription for page indicator dots
    - _Requirements: 8.1_
  
  - [x] 13.2 Ensure minimum touch targets (48dp)
    - Verify Get Started button meets minimum size
    - Verify page indicator dots are tappable if needed
    - _Requirements: 8.6_

- [x] 13.3 Write property test for design system color compliance
  - **Property 8: Design System Color Compliance**
  - **Validates: Requirements 8.1, 8.3**

- [x] 14. Checkpoint - Ensure all tests pass
  - Run all unit tests and property tests
  - Verify onboarding flow works end-to-end
  - Test on different screen sizes
  - Ensure all tests pass, ask the user if questions arise.

- [x] 15. Write integration tests for full onboarding flow
  - Test launching app with cleared SharedPreferences shows OnboardingActivity
  - Test swiping through all 5 screens
  - Test clicking "Get Started" navigates to MainActivity
  - Test launching app after completion skips onboarding
  - _Requirements: 9.1, 9.3, 1.2, 1.3, 6.4_

## Notes

- All tasks are required for comprehensive implementation
- Each task references specific requirements for traceability
- Property tests validate universal correctness properties
- Unit tests validate specific examples and edge cases
- The implementation follows the CalorieChase design system with neon colors and dark theme
- All fragments use consistent layout patterns with centered content and dark backgrounds
