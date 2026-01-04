# Implementation Plan: UI Layout Refinement

## Overview

This implementation plan systematically refines all 15 layout files in the CalorieChase Android application to ensure professional quality, strict design system compliance, and conceptual integrity. The work is organized into four phases based on functional categories, with each phase building upon established patterns.

## Tasks

- [x] 1. Phase 1: Foundation Layouts (Splash & Onboarding)
  - Refine splash screen and onboarding flow layouts
  - Establish baseline patterns for other layouts

- [x] 1.1 Refine activity_splash.xml
  - Replace hardcoded colors with theme attributes
  - Ensure Theme.CalorieChase.Splash is properly configured
  - Verify fullscreen attributes (windowNoTitle, windowFullscreen)
  - Add proper contentDescription to logo elements
  - _Requirements: 1.1, 4.1, 5.1_

- [x] 1.2 Refine activity_onboarding.xml
  - Apply theme attributes to ViewPager2 and TabLayout
  - Verify tab indicator styling uses tab_indicator_selector
  - Ensure 32dp bottom margin for page indicators
  - Add contentDescription to page indicator
  - _Requirements: 1.1, 2.1, 4.1, 10.5_

- [x] 1.3 Refine fragment_welcome.xml
  - Replace inline text styling with TextAppearance.CalorieChase styles
  - Apply neon_orange using theme attribute for logo text
  - Normalize padding to 20dp
  - Ensure ImageView uses centerInside scaleType
  - Add proper contentDescription to all images
  - _Requirements: 1.2, 2.2, 4.1, 6.1, 6.3, 9.5, 10.1_

- [x] 1.4 Refine fragment_progress.xml
  - Replace inline text styling with TextAppearance styles
  - Apply neon color theme attributes to stat labels
  - Normalize padding and margins to 4dp increments
  - Add contentDescription to all icon ImageViews
  - Ensure 48dp minimum touch targets for interactive elements
  - _Requirements: 1.2, 2.1, 4.1, 6.2, 10.1_

- [x] 1.5 Refine fragment_get_started.xml
  - Apply Widget.CalorieChase.Button.Orange style to button
  - Verify button height is 56dp
  - Normalize horizontal margins to 40dp
  - Normalize bottom margin to 60dp
  - Add contentDescription to background image and button
  - _Requirements: 1.4, 2.4, 4.1, 7.1, 10.4_

- [x] 2. Phase 2: Authentication Layout
  - Refine authentication screen with form inputs and social login

- [x] 2.1 Refine activity_auth.xml
  - Replace all hardcoded colors with theme attributes
  - Apply Widget.CalorieChase.CardView style to form card
  - Apply Widget.CalorieChase.Button.Green style to submit button
  - Ensure TextInputLayout uses outline boxBackgroundMode
  - Apply neon_blue theme attribute to TextInputLayout stroke and hint colors
  - Apply neon_blue tint to TextInputLayout start icons
  - Ensure password field uses endIconMode="password_toggle"
  - Replace inline text styling with TextAppearance styles
  - Normalize all padding/margins to 4dp increments
  - Add contentDescription to all ImageButtons (Google, Facebook)
  - Ensure social login buttons use round_button_bg
  - Verify button height is 64dp
  - _Requirements: 1.1, 1.2, 1.3, 1.4, 2.1, 2.4, 4.2, 7.1, 11.1, 11.2, 11.3, 11.4_

- [x] 3. Phase 3: Main Navigation Layouts
  - Refine main app navigation and primary feature screens

- [x] 3.1 Refine activity_main.xml
  - Apply theme attributes to bottom navigation background
  - Ensure navigation bar height is 70dp
  - Replace hardcoded colors with theme attributes
  - Add contentDescription to navigation items
  - _Requirements: 1.1, 4.1, 5.5_

- [x] 3.2 Refine fragment_home.xml
  - Replace all hardcoded colors with theme attributes
  - Apply Widget.CalorieChase.CardView styles to stat cards
  - Apply Widget.CalorieChase.CardView.Map style to map card
  - Apply Widget.CalorieChase.Button.Green style to Play button
  - Replace inline text styling with TextAppearance styles
  - Apply neon color theme attributes to stat icons and text
  - Normalize all padding/margins to 4dp increments (main padding 20dp)
  - Ensure stat cards are 160dp height
  - Ensure map card is 450dp height
  - Ensure Play button is 64dp height
  - Add contentDescription to all ImageViews and ImageButtons
  - Ensure profile icon is 50dp with proper background
  - Ensure notification button is 48dp minimum touch target
  - Verify calendar day items are 60dp height
  - _Requirements: 1.1, 1.2, 1.3, 1.4, 1.5, 2.1, 2.2, 2.4, 4.1, 4.2, 6.1, 6.3, 7.1, 12.1, 12.2_

- [x] 3.3 Refine fragment_dashboard.xml
  - Replace all hardcoded colors with theme attributes
  - Apply Widget.CalorieChase.CardView colored variants (Blue, Orange, Red, Green)
  - Replace inline text styling with TextAppearance styles
  - Apply TextAppearance.CalorieChase.Stat with color variants to stat values
  - Apply Widget.CalorieChase.Icon color styles to stat icons
  - Normalize all padding/margins to 4dp increments (main padding 20dp)
  - Ensure stat cards are 120dp height
  - Add contentDescription to all ImageViews
  - _Requirements: 1.1, 1.2, 1.3, 1.5, 2.1, 2.2, 4.1, 6.1, 6.4, 8.1, 8.3_

- [x] 3.4 Refine fragment_ai.xml
  - Replace all hardcoded colors with theme attributes
  - Apply appropriate Widget.CalorieChase styles to components
  - Replace inline text styling with TextAppearance styles
  - Normalize all padding/margins to 4dp increments
  - Add contentDescription to all images and interactive elements
  - Ensure consistent styling with other main fragments
  - _Requirements: 1.1, 1.2, 2.1, 2.2, 4.1, 4.4_

- [x] 3.5 Refine fragment_treasure.xml
  - Replace all hardcoded colors with theme attributes
  - Apply appropriate Widget.CalorieChase styles to components
  - Replace inline text styling with TextAppearance styles
  - Apply neon_purple theme attribute for treasure-related accents
  - Normalize all padding/margins to 4dp increments
  - Add contentDescription to all images and interactive elements
  - Ensure consistent styling with other main fragments
  - _Requirements: 1.1, 1.2, 2.1, 2.2, 4.1, 4.4_

- [x] 4. Phase 4: Running Feature Layouts
  - Refine running activity, summary, and form layouts

- [x] 4.1 Refine activity_running.xml
  - Replace all hardcoded colors with theme attributes
  - Apply Widget.CalorieChase.CardView.Map style to map card
  - Apply Widget.CalorieChase.Button.Orange style to pause/resume button
  - Apply Widget.CalorieChase.Button style with neon_red background to finish button
  - Replace inline text styling with TextAppearance styles
  - Apply neon color theme attributes (blue, orange, green, red) to stats
  - Normalize all padding/margins to 4dp increments
  - Ensure map card is 350dp height
  - Ensure control buttons are 64dp height
  - Add contentDescription to all ImageViews
  - Verify distance value uses 64sp text size with neon_blue
  - _Requirements: 1.1, 1.2, 1.3, 1.4, 2.1, 2.4, 4.1, 6.4, 7.1, 12.1, 12.2_

- [x] 4.2 Refine activity_run_summary.xml
  - Replace all hardcoded colors with theme attributes
  - Apply Widget.CalorieChase.CardView styles to summary cards
  - Apply Widget.CalorieChase.CardView.Map style to map preview
  - Apply Widget.CalorieChase.Button styles to action buttons
  - Replace inline text styling with TextAppearance styles
  - Apply neon color theme attributes to stats
  - Normalize all padding/margins to 4dp increments
  - Add contentDescription to all images and buttons
  - Ensure buttons are 56-64dp height
  - _Requirements: 1.1, 1.2, 1.3, 1.4, 2.1, 2.4, 4.1, 4.2, 12.1_

- [x] 4.3 Refine activity_route_form.xml
  - Replace all hardcoded colors with theme attributes
  - Apply Widget.CalorieChase.CardView style to form container
  - Apply Widget.CalorieChase.Button.Orange style to save button
  - Ensure TextInputLayout uses outline boxBackgroundMode
  - Apply neon_blue theme attribute to TextInputLayout stroke and hint colors
  - Apply neon_blue tint to TextInputLayout start icons
  - Replace inline text styling with TextAppearance styles
  - Normalize all padding/margins to 4dp increments
  - Add contentDescription to form inputs
  - Ensure save button is 64dp height
  - _Requirements: 1.1, 1.2, 1.3, 1.4, 2.1, 2.4, 4.5, 7.1, 11.1, 11.2, 11.3_

- [x] 4.4 Refine activity_map_picker.xml
  - Replace all hardcoded colors with theme attributes
  - Apply Widget.CalorieChase.Button.Orange style to confirm button
  - Apply semi-transparent dark background to search bar overlay
  - Replace inline text styling with TextAppearance styles
  - Normalize all padding/margins to 4dp increments
  - Add contentDescription to interactive elements
  - Ensure confirm button is 64dp height
  - Ensure search bar has proper elevation and styling
  - _Requirements: 1.1, 1.2, 1.4, 2.1, 2.4, 4.4, 7.1, 12.5_

- [x] 5. Checkpoint - Visual verification and testing
  - Ensure all layouts compile without errors
  - Verify visual consistency across all refined layouts
  - Test accessibility with TalkBack
  - Ask the user if questions arise

- [ ]* 6. Write layout validation unit tests
  - Create tests to verify layouts inflate correctly
  - Test that all required views are present with correct IDs
  - Test that theme attributes resolve correctly
  - _Requirements: All_

- [ ]* 7. Write design system compliance property tests
  - **Property 1: Color Attribute Consistency**
  - **Validates: Requirements 1.1**

- [ ]* 7.1 Write property test for color attribute usage
  - Test that all color references use theme attributes instead of hardcoded values
  - Generate random layout samples and verify no hardcoded colors
  - _Requirements: 1.1_

- [ ]* 7.2 Write property test for typography style consistency
  - **Property 2: Typography Style Consistency**
  - **Validates: Requirements 1.2, 6.1, 6.2, 6.3, 6.4, 6.5**
  - Test that all text components use TextAppearance styles
  - Generate random TextView samples and verify no inline styling
  - _Requirements: 1.2, 6.1, 6.2, 6.3, 6.4, 6.5_

- [ ]* 7.3 Write property test for spacing increment compliance
  - **Property 4: Spacing Increment Compliance**
  - **Validates: Requirements 2.1, 2.2, 2.3**
  - Test that all padding/margin values are multiples of 4dp
  - Generate random dimension values and verify 4dp increments
  - _Requirements: 2.1, 2.2, 2.3_

- [ ]* 7.4 Write property test for touch target minimum size
  - **Property 5: Touch Target Minimum Size**
  - **Validates: Requirements 2.5, 4.4**
  - Test that all interactive elements meet 48dp minimum
  - Generate random interactive views and verify size requirements
  - _Requirements: 2.5, 4.4_

- [ ]* 7.5 Write property test for content description presence
  - **Property 6: Content Description Presence**
  - **Validates: Requirements 4.1, 4.2, 4.3**
  - Test that all ImageView and ImageButton elements have contentDescription
  - Generate random image views and verify attribute presence
  - _Requirements: 4.1, 4.2, 4.3_

- [ ]* 8. Write accessibility compliance tests
  - Test that all interactive elements are focusable
  - Test that form inputs have proper labels
  - Test that minimum touch targets are met
  - _Requirements: 4.1, 4.2, 4.4, 4.5_

- [ ]* 9. Write visual regression tests
  - Create screenshot tests for each refined layout
  - Compare before/after visual appearance
  - Verify theme consistency across layouts
  - _Requirements: All_

- [x] 10. Final checkpoint - Complete verification
  - Run all tests and ensure they pass
  - Perform final visual inspection of all layouts
  - Verify app builds and runs correctly
  - Ask the user if questions arise

## Notes

- Tasks marked with `*` are optional and can be skipped for faster completion
- Each task references specific requirements for traceability
- Checkpoints ensure incremental validation
- Property tests validate universal correctness properties across all layouts
- Unit tests validate specific layout configurations
- All refinements maintain existing view IDs and functionality
- Phases build upon each other to establish consistent patterns
