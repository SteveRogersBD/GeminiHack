# Requirements Document

## Introduction

The CalorieChase onboarding flow introduces new users to the app's core features through an interactive ViewPager2-based experience. The onboarding consists of 5 screens that showcase the app's key value propositions with neon-themed visuals consistent with the CalorieChase brand identity.

## Glossary

- **Onboarding_Screen**: A single page within the ViewPager2 that presents one feature or concept to the user
- **ViewPager2**: Android component that allows horizontal swipe navigation between screens
- **Neon_Theme**: The CalorieChase brand visual style featuring bright neon colors (orange, green, blue, red) on dark backgrounds
- **Get_Started_Button**: The final call-to-action button that completes onboarding and navigates to the main app

## Requirements

### Requirement 1: ViewPager2 Navigation

**User Story:** As a new user, I want to swipe through onboarding screens, so that I can learn about the app's features at my own pace.

#### Acceptance Criteria

1. WHEN the onboarding activity launches, THE Onboarding_Screen SHALL display the first screen (Welcome)
2. WHEN a user swipes left, THE ViewPager2 SHALL navigate to the next screen with smooth animation
3. WHEN a user swipes right, THE ViewPager2 SHALL navigate to the previous screen with smooth animation
4. WHEN a user is on the first screen, THE ViewPager2 SHALL prevent backward navigation
5. THE ViewPager2 SHALL contain exactly 5 screens in sequential order

### Requirement 2: Welcome Screen (Screen 1)

**User Story:** As a new user, I want to see a welcoming introduction, so that I understand what the app is about.

#### Acceptance Criteria

1. THE Welcome_Screen SHALL display the "CalorieChase" logo in large neon orange text
2. THE Welcome_Screen SHALL display the runner image from drawable/runner
3. THE Welcome_Screen SHALL display the tagline "Burn the calorie, chase the fat."
4. THE Welcome_Screen SHALL use the dark theme background color
5. THE Welcome_Screen SHALL use neon orange as the primary accent color

### Requirement 3: Treasure Hunt Screen (Screen 2)

**User Story:** As a new user, I want to learn about the treasure hunt feature, so that I understand this unique gamification element.

#### Acceptance Criteria

1. THE Treasure_Screen SHALL display the treasure image from drawable/treasure
2. THE Treasure_Screen SHALL display the heading "Discover Hidden Treasures While You Run"
3. THE Treasure_Screen SHALL use neon green as the primary accent color
4. THE Treasure_Screen SHALL use the dark theme background color

### Requirement 4: Track Progress Screen (Screen 3)

**User Story:** As a new user, I want to see how the app tracks my fitness progress, so that I know what metrics are monitored.

#### Acceptance Criteria

1. THE Progress_Screen SHALL display the step image from drawable/step
2. THE Progress_Screen SHALL display the heading "Watch Your Fitness Goals Come Alive"
3. THE Progress_Screen SHALL preview stat types: steps, calories, and distance
4. THE Progress_Screen SHALL use neon blue, orange, and red accent colors for different stats
5. THE Progress_Screen SHALL use the dark theme background color

### Requirement 5: AI Support Screen (Screen 4)

**User Story:** As a new user, I want to learn about AI-powered track finding, so that I understand this intelligent feature.

#### Acceptance Criteria

1. THE AI_Screen SHALL display the ai_track image from drawable/ai_track
2. THE AI_Screen SHALL display the heading "Use AI to find a track"
3. THE AI_Screen SHALL use the dark theme background color
4. THE AI_Screen SHALL use appropriate neon accent colors consistent with the theme

### Requirement 6: Get Started Screen (Screen 5)

**User Story:** As a new user, I want to complete onboarding and start using the app, so that I can begin my fitness journey.

#### Acceptance Criteria

1. THE Get_Started_Screen SHALL display the finish image from drawable/finish.jpg as a full-screen background
2. THE Get_Started_Screen SHALL apply a dark overlay mask on top of the background image
3. THE Get_Started_Screen SHALL display a "Get Started" button using the CalorieChase button style
4. WHEN the Get Started button is clicked, THE Onboarding_Screen SHALL navigate to the main app activity
5. THE Get_Started_Button SHALL use neon orange or green color consistent with the theme

### Requirement 7: Page Indicators

**User Story:** As a new user, I want to see which screen I'm currently viewing, so that I know my progress through onboarding.

#### Acceptance Criteria

1. THE Onboarding_Screen SHALL display page indicator dots at the bottom of each screen
2. WHEN a screen is active, THE Page_Indicator SHALL highlight the corresponding dot
3. THE Page_Indicator SHALL show 5 dots representing the 5 onboarding screens
4. THE Page_Indicator SHALL use neon colors for the active dot and muted colors for inactive dots

### Requirement 8: Design System Compliance

**User Story:** As a developer, I want the onboarding screens to follow the CalorieChase design system, so that the visual experience is consistent with the rest of the app.

#### Acceptance Criteria

1. THE Onboarding_Screen SHALL use colors defined in values/colors.xml
2. THE Onboarding_Screen SHALL use the dark theme background (dark_bg #121212)
3. THE Onboarding_Screen SHALL use neon colors from the brand palette
4. THE Onboarding_Screen SHALL use appropriate text styles from TextAppearance.CalorieChase
5. THE Get_Started_Button SHALL use Widget.CalorieChase.Button style
6. THE Onboarding_Screen SHALL maintain 20dp standard padding where appropriate

### Requirement 9: Activity Lifecycle

**User Story:** As a user, I want to see onboarding only once, so that I'm not repeatedly shown the same introduction.

#### Acceptance Criteria

1. WHEN the app launches for the first time, THE System SHALL display the onboarding activity
2. WHEN onboarding is completed, THE System SHALL store a flag indicating completion
3. WHEN the app launches subsequently, THE System SHALL skip onboarding and go directly to the main activity
4. THE System SHALL use SharedPreferences to persist the onboarding completion state
