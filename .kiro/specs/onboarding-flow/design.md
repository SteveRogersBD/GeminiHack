# Design Document: Onboarding Flow

## Overview

The onboarding flow provides a first-time user experience that introduces CalorieChase's core features through a 5-screen ViewPager2 carousel. Each screen highlights a key value proposition with visually engaging neon-themed graphics consistent with the app's dark aesthetic. The flow concludes with a call-to-action that transitions users into the main application.

## Architecture

### Component Structure

```
OnboardingActivity
├── ViewPager2 (horizontal scrolling)
│   ├── OnboardingAdapter (FragmentStateAdapter)
│   │   ├── WelcomeFragment (Screen 1)
│   │   ├── TreasureFragment (Screen 2)
│   │   ├── ProgressFragment (Screen 3)
│   │   ├── AIFragment (Screen 4)
│   │   └── GetStartedFragment (Screen 5)
│   └── PageIndicator (custom view or TabLayout)
└── SharedPreferences (onboarding completion flag)
```

### Navigation Flow

```mermaid
graph LR
    A[App Launch] --> B{First Time?}
    B -->|Yes| C[OnboardingActivity]
    B -->|No| D[MainActivity]
    C --> E[Screen 1: Welcome]
    E --> F[Screen 2: Treasure]
    F --> G[Screen 3: Progress]
    G --> H[Screen 4: AI]
    H --> I[Screen 5: Get Started]
    I -->|Button Click| D
```

## Components and Interfaces

### 1. OnboardingActivity

**Responsibilities:**
- Host ViewPager2 and manage fragment lifecycle
- Handle page indicator updates
- Check onboarding completion status on launch
- Navigate to MainActivity after completion

**Key Methods:**
```java
public class OnboardingActivity extends AppCompatActivity {
    private ViewPager2 viewPager;
    private OnboardingAdapter adapter;
    private TabLayout pageIndicator;
    
    void setupViewPager();
    void setupPageIndicator();
    boolean isOnboardingCompleted();
    void markOnboardingCompleted();
    void navigateToMainActivity();
}
```

### 2. OnboardingAdapter

**Responsibilities:**
- Manage fragment instances for each onboarding screen
- Provide fragment count to ViewPager2

**Key Methods:**
```java
public class OnboardingAdapter extends FragmentStateAdapter {
    Fragment createFragment(int position);
    int getItemCount(); // Returns 5
}
```

### 3. Onboarding Fragments

Each fragment represents one screen with specific content:

**WelcomeFragment (Screen 1):**
- Large "CalorieChase" logo (TextView with neon_orange)
- Runner image (ImageView)
- Tagline text (TextView)

**TreasureFragment (Screen 2):**
- Treasure image (ImageView)
- Heading with neon_green accent

**ProgressFragment (Screen 3):**
- Step icon (ImageView)
- Heading text
- Preview of stat types with colored icons

**AIFragment (Screen 4):**
- AI track image (ImageView)
- Heading text

**GetStartedFragment (Screen 5):**
- Full-screen background image (finish.jpg)
- Dark overlay (View with semi-transparent background)
- "Get Started" button (MaterialButton)
- Click listener to complete onboarding

### 4. Page Indicator

**Implementation Options:**
- **Option A:** TabLayout with custom tab indicators (dots)
- **Option B:** Custom LinearLayout with ImageView dots

**Behavior:**
- Display 5 dots horizontally centered at bottom
- Active dot: neon_orange color, larger size (10dp)
- Inactive dots: text_tertiary color, smaller size (8dp)
- Update on page change

## Data Models

### OnboardingPreferences

**Storage:** SharedPreferences
**Key:** `"onboarding_completed"`
**Type:** Boolean
**Default:** false

**Methods:**
```java
public class OnboardingPreferences {
    private SharedPreferences prefs;
    
    boolean isCompleted();
    void setCompleted(boolean completed);
}
```

## Correctness Properties

*A property is a characteristic or behavior that should hold true across all valid executions of a system—essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.*

### Property 1: ViewPager2 Screen Count Invariant
*For any* instance of OnboardingActivity, the ViewPager2 adapter should always return exactly 5 as the item count.

**Validates: Requirements 1.5**

### Property 2: Page Navigation Bounds
*For any* ViewPager2 current position, swiping right from position 0 should not change the position, and swiping left from position 4 should not change the position.

**Validates: Requirements 1.4**

### Property 3: Onboarding Completion Persistence
*For any* completion of the onboarding flow, querying SharedPreferences immediately after should return true for the onboarding_completed flag.

**Validates: Requirements 9.2**

### Property 4: First Launch Detection
*For any* fresh app installation, the first launch should navigate to OnboardingActivity, and subsequent launches should navigate to MainActivity.

**Validates: Requirements 9.1, 9.3**

### Property 5: Fragment Position Mapping
*For any* valid position (0-4) passed to the adapter's createFragment method, the returned fragment should match the expected screen type for that position.

**Validates: Requirements 1.1, 2.1, 3.1, 4.1, 5.1, 6.1**

### Property 6: Page Indicator Synchronization
*For any* ViewPager2 page change, the page indicator should update to highlight the dot corresponding to the new current position.

**Validates: Requirements 7.1, 7.2**

### Property 7: Get Started Button Navigation
*For any* click on the Get Started button, the app should navigate to MainActivity and mark onboarding as completed.

**Validates: Requirements 6.4, 6.5**

### Property 8: Design System Color Compliance
*For any* onboarding screen, all neon accent colors used should be from the defined color palette (neon_orange, neon_green, neon_blue, neon_red).

**Validates: Requirements 8.1, 8.3**

## Error Handling

### Scenario 1: Missing Drawable Resources
**Error:** Image resources (runner, treasure, step, ai_track, finish.jpg) not found
**Handling:** 
- Use placeholder colored backgrounds with text labels during development
- Log warning but don't crash
- Production: Ensure all resources are included in build

### Scenario 2: SharedPreferences Access Failure
**Error:** Unable to read/write onboarding completion flag
**Handling:**
- Default to showing onboarding if read fails
- Log error for debugging
- Attempt to write completion flag; if fails, user may see onboarding again (acceptable degradation)

### Scenario 3: Fragment Transaction Failure
**Error:** ViewPager2 unable to create or display fragment
**Handling:**
- Log error with position and fragment type
- Display error message to user
- Provide "Skip" button to bypass onboarding

### Scenario 4: Navigation to MainActivity Failure
**Error:** Intent to launch MainActivity fails
**Handling:**
- Log error
- Retry navigation once
- If still fails, finish OnboardingActivity (system will handle app state)

## Testing Strategy

### Unit Tests

**OnboardingPreferences Tests:**
- Test initial state returns false
- Test setting completed to true persists correctly
- Test reading after writing returns correct value

**OnboardingAdapter Tests:**
- Test getItemCount returns 5
- Test createFragment returns correct fragment type for each position (0-4)
- Test createFragment with invalid position (edge case)

**Fragment Tests:**
- Test each fragment inflates correct layout
- Test button click listeners are attached (GetStartedFragment)

### Property-Based Tests

Property-based tests will use JUnit with custom generators for testing universal properties. Each test will run a minimum of 100 iterations.

**Test Configuration:**
- Framework: JUnit 4 with custom property test utilities
- Iterations: 100 per property test
- Tag format: `// Feature: onboarding-flow, Property {N}: {description}`

**Property Test 1: Screen Count Invariant**
```java
// Feature: onboarding-flow, Property 1: ViewPager2 Screen Count Invariant
@Test
public void testScreenCountInvariant() {
    // For any OnboardingActivity instance
    // Verify adapter.getItemCount() == 5
}
```

**Property Test 2: Navigation Bounds**
```java
// Feature: onboarding-flow, Property 2: Page Navigation Bounds
@Test
public void testNavigationBounds() {
    // For any ViewPager2 at position 0, verify cannot go to -1
    // For any ViewPager2 at position 4, verify cannot go to 5
}
```

**Property Test 3: Completion Persistence**
```java
// Feature: onboarding-flow, Property 3: Onboarding Completion Persistence
@Test
public void testCompletionPersistence() {
    // For any completion action
    // Verify SharedPreferences.getBoolean("onboarding_completed") == true
}
```

**Property Test 4: First Launch Detection**
```java
// Feature: onboarding-flow, Property 4: First Launch Detection
@Test
public void testFirstLaunchDetection() {
    // For any fresh SharedPreferences (cleared)
    // Verify isOnboardingCompleted() == false
    // For any SharedPreferences with flag set
    // Verify isOnboardingCompleted() == true
}
```

**Property Test 5: Fragment Position Mapping**
```java
// Feature: onboarding-flow, Property 5: Fragment Position Mapping
@Test
public void testFragmentPositionMapping() {
    // For any position in [0, 1, 2, 3, 4]
    // Verify createFragment(position) returns correct fragment type
}
```

**Property Test 6: Page Indicator Synchronization**
```java
// Feature: onboarding-flow, Property 6: Page Indicator Synchronization
@Test
public void testPageIndicatorSync() {
    // For any page change from position A to position B
    // Verify indicator highlights dot at position B
}
```

**Property Test 7: Get Started Navigation**
```java
// Feature: onboarding-flow, Property 7: Get Started Button Navigation
@Test
public void testGetStartedNavigation() {
    // For any click on Get Started button
    // Verify MainActivity intent is created
    // Verify onboarding completion flag is set
}
```

**Property Test 8: Color Compliance**
```java
// Feature: onboarding-flow, Property 8: Design System Color Compliance
@Test
public void testColorCompliance() {
    // For any TextView with neon accent
    // Verify color is one of: neon_orange, neon_green, neon_blue, neon_red
}
```

### Integration Tests

**Full Onboarding Flow:**
- Launch app with cleared SharedPreferences
- Verify OnboardingActivity starts
- Swipe through all 5 screens
- Click "Get Started"
- Verify MainActivity launches
- Verify onboarding completion flag is set

**Skip Onboarding Flow:**
- Launch app with onboarding_completed = true
- Verify MainActivity starts directly
- Verify OnboardingActivity is not shown

### UI Tests (Espresso)

**Screen Content Verification:**
- Verify each screen displays correct images and text
- Verify page indicators update correctly
- Verify Get Started button is clickable

**Swipe Gestures:**
- Test left swipe advances to next screen
- Test right swipe returns to previous screen
- Test boundary conditions (first and last screens)

## Implementation Notes

### Layout Structure

Each fragment will use a vertical LinearLayout with:
- Centered content (gravity="center")
- Dark background (android:background="?attr/android:colorBackground")
- Standard padding (20dp)

### Image Sizing

- Logo/heading images: 200dp x 200dp (wrap_content with scaleType="centerInside")
- Background image (Screen 5): match_parent for full-screen coverage

### Button Styling

Get Started button:
- Style: `@style/Widget.CalorieChase.Button.Orange`
- Width: match_parent with 40dp horizontal margin
- Height: 56dp
- Text: "Get Started"

### Page Indicator Styling

Using TabLayout:
- Background: transparent
- Tab indicator color: neon_orange
- Tab text: empty (dots only)
- Custom tab view with circular drawable

### Overlay for Screen 5

Dark overlay implementation:
```xml
<View
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#AA000000" />
```
(Semi-transparent black: 66% opacity)

### SharedPreferences Key

```java
private static final String PREFS_NAME = "CalorieChasePrefs";
private static final String KEY_ONBOARDING_COMPLETED = "onboarding_completed";
```

## Dependencies

**Required Android Components:**
- ViewPager2: `androidx.viewpager2:viewpager2:1.0.0`
- Material Components: Already included
- Fragment: `androidx.fragment:fragment:1.5.0`

**Existing Resources:**
- All drawable assets (runner, treasure, step, ai_track, finish.jpg)
- Color definitions (colors.xml)
- Theme styles (themes.xml)
- Button styles (Widget.CalorieChase.Button.Orange)

## Accessibility Considerations

- Add content descriptions to all ImageViews
- Ensure text contrast meets WCAG AA standards (white text on dark background)
- Minimum touch target size: 48dp (Get Started button meets this)
- Support TalkBack for screen reader users
- Page indicator should announce current page number

## Performance Considerations

- Use FragmentStateAdapter for efficient fragment management
- Lazy load fragments (ViewPager2 default behavior)
- Optimize image sizes (compress finish.jpg if large)
- Avoid animations on low-end devices (check Build.VERSION)
