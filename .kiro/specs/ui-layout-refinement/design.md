# Design Document: UI Layout Refinement

## Overview

This design document outlines the systematic approach to refining all 15 layout files in the CalorieChase Android application. The goal is to ensure professional quality, strict adherence to the design system, and conceptual integrity across the entire user interface. This refinement will improve maintainability, accessibility, and visual consistency while preserving existing functionality.

## Architecture

### Layout Categories

The layouts are organized into four functional categories:

1. **Authentication & Onboarding** (4 layouts)
   - `activity_splash.xml` - Initial splash screen
   - `activity_onboarding.xml` - ViewPager2 container for onboarding
   - `fragment_welcome.xml` - First onboarding screen
   - `fragment_progress.xml` - Second onboarding screen
   - `fragment_get_started.xml` - Final onboarding screen
   - `activity_auth.xml` - Login/Register screen

2. **Main Navigation** (4 layouts)
   - `activity_main.xml` - Bottom navigation container
   - `fragment_home.xml` - Home screen with map and stats
   - `fragment_dashboard.xml` - Dashboard with metrics
   - `fragment_ai.xml` - AI features screen
   - `fragment_treasure.xml` - Treasure hunt screen

3. **Running Features** (3 layouts)
   - `activity_running.xml` - Active run tracking
   - `activity_run_summary.xml` - Post-run summary
   - `activity_route_form.xml` - Route creation form
   - `activity_map_picker.xml` - Map location picker

### Design System Integration

All layouts will strictly follow the CalorieChase design system:

**Color Usage Pattern:**
```
Background: gradient_background or ?attr/android:colorBackground
Surface: ?attr/colorSurface or ?attr/colorSurfaceVariant
Text Primary: ?attr/colorOnBackground
Text Secondary: ?attr/colorOnSurfaceVariant
Accent Colors: ?attr/neonOrange, neonGreen, neonBlue, neonRed, neonPurple
```

**Typography Pattern:**
```
Headlines: @style/TextAppearance.CalorieChase.Headline
Titles: @style/TextAppearance.CalorieChase.Title
Body: @style/TextAppearance.CalorieChase.Body
Stats: @style/TextAppearance.CalorieChase.Stat.[Color]
```

**Component Pattern:**
```
Cards: @style/Widget.CalorieChase.CardView.[Variant]
Buttons: @style/Widget.CalorieChase.Button.[Variant]
Icons: @style/Widget.CalorieChase.Icon.[Color]
```

## Components and Interfaces

### Layout Refinement Strategy

Each layout will be refined following this systematic approach:

#### 1. Color Attribute Conversion
- Replace all hardcoded colors with theme attributes
- Example: `android:textColor="#FFFFFF"` → `android:textColor="?attr/colorOnBackground"`
- Example: `android:background="#161b22"` → `android:background="?attr/colorSurfaceVariant"`

#### 2. Typography Standardization
- Replace inline text styling with TextAppearance styles
- Remove redundant textSize and textColor when using TextAppearance
- Example: `android:textSize="20sp" android:textStyle="bold"` → `android:textAppearance="@style/TextAppearance.CalorieChase.Title"`

#### 3. Component Style Application
- Apply appropriate Widget styles to all components
- Ensure CardView uses Widget.CalorieChase.CardView variants
- Ensure MaterialButton uses Widget.CalorieChase.Button variants
- Example: `<androidx.cardview.widget.CardView>` → `<androidx.cardview.widget.CardView style="@style/Widget.CalorieChase.CardView.Blue">`

#### 4. Spacing Normalization
- Standardize all padding/margin values to 4dp increments
- Main content padding: 20dp
- Section spacing: 16-24dp
- Card margins: 12-16dp
- Example: `android:padding="18dp"` → `android:padding="20dp"`

#### 5. Accessibility Enhancement
- Add contentDescription to all ImageView and ImageButton elements
- Ensure decorative images have null or empty contentDescription
- Add clickable and focusable attributes to interactive text
- Ensure minimum 48dp touch targets

#### 6. Layout Hierarchy Optimization
- Reduce nesting depth where possible
- Use ConstraintLayout for complex positioning
- Use LinearLayout with layout_weight for flexible layouts
- Remove unnecessary wrapper layouts

## Data Models

### Layout Refinement Checklist

For each layout file, the following checklist will be applied:

```kotlin
data class LayoutRefinementChecklist(
    val fileName: String,
    val checks: List<RefinementCheck>
)

data class RefinementCheck(
    val category: CheckCategory,
    val description: String,
    val status: CheckStatus
)

enum class CheckCategory {
    COLOR_ATTRIBUTES,
    TYPOGRAPHY,
    COMPONENT_STYLES,
    SPACING,
    ACCESSIBILITY,
    HIERARCHY
}

enum class CheckStatus {
    NOT_STARTED,
    IN_PROGRESS,
    COMPLETED
}
```

### Layout-Specific Refinements

#### Authentication & Onboarding Layouts

**activity_splash.xml:**
- Use Theme.CalorieChase.Splash with splash_gradient_bg
- Ensure fullscreen with windowNoTitle and windowFullscreen
- Center logo with appropriate sizing

**activity_onboarding.xml:**
- ViewPager2 with TabLayout page indicators
- Use tab_indicator_selector for dot indicators
- Ensure proper bottom margin for indicators (32dp)

**fragment_welcome.xml:**
- Center-aligned content with 20dp padding
- Logo text using TextAppearance.CalorieChase.Headline with neon_orange
- Runner image 200dp with centerInside scaleType
- Tagline using TextAppearance.CalorieChase.Body

**fragment_progress.xml:**
- Center-aligned content with 20dp padding
- Heading using TextAppearance.CalorieChase.Title
- Stats preview with horizontal LinearLayout
- Icon tints using neon colors (blue, orange, red)

**fragment_get_started.xml:**
- FrameLayout with background image and dark overlay
- Full-width button with 40dp horizontal margins
- Button at bottom with 60dp bottom margin
- Use Widget.CalorieChase.Button.Orange style

**activity_auth.xml:**
- ScrollView with gradient_background
- Form card using Widget.CalorieChase.CardView
- Tab switcher for Login/Register
- TextInputLayout with outline style and neon_blue accents
- Social login buttons with round_button_bg
- Full-width submit button using Widget.CalorieChase.Button.Green

#### Main Navigation Layouts

**activity_main.xml:**
- Bottom navigation with 70dp height
- ViewPager2 for swipeable fragments
- Navigation items with icon + text
- Use colorSurface for navigation background

**fragment_home.xml:**
- ScrollView with gradient_background and 20dp padding
- Profile header with 50dp circular icon
- Weekly calendar with 60dp height items
- Stats cards using Widget.CalorieChase.CardView (160dp height)
- Map card using Widget.CalorieChase.CardView.Map (450dp height)
- Play button using Widget.CalorieChase.Button.Green (64dp height)

**fragment_dashboard.xml:**
- ScrollView with gradient_background and 20dp padding
- Dashboard headline using TextAppearance.CalorieChase.Headline
- 2x2 grid of stat cards using colored CardView variants
- Each card 120dp height with centered content
- RecyclerView for recent runs list

**fragment_ai.xml:**
- Similar structure to other main fragments
- AI-specific content with appropriate neon accents
- Consistent padding and spacing

**fragment_treasure.xml:**
- Treasure hunt specific UI
- Consistent with main navigation styling
- Use neon_purple for treasure-related accents

#### Running Feature Layouts

**activity_running.xml:**
- RelativeLayout with gradient_background
- Map card at top (350dp height) using Widget.CalorieChase.CardView.Map
- Large distance display (64sp) with neon_blue color
- Stats grid with 3 columns (duration, pace, calories)
- Control buttons at bottom (pause/resume, finish)
- Pause button using Widget.CalorieChase.Button.Orange
- Finish button using Widget.CalorieChase.Button with neon_red background

**activity_run_summary.xml:**
- ScrollView with gradient_background
- Summary header with completion message
- Map preview card
- Stats summary cards
- Share and save buttons
- Consistent with running activity styling

**activity_route_form.xml:**
- Form layout with TextInputLayout fields
- Route name, distance, difficulty inputs
- Map preview for route visualization
- Save button using Widget.CalorieChase.Button.Orange

**activity_map_picker.xml:**
- Full-screen map with overlay controls
- Search bar at top
- Confirm location button at bottom
- Use semi-transparent dark backgrounds for controls

## Correctness Properties

*A property is a characteristic or behavior that should hold true across all valid executions of a system—essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.*

### Property 1: Color Attribute Consistency
*For any* layout file in the Layout_System, all color references should use theme attributes (`?attr/`) instead of hardcoded color values, ensuring consistent theming and maintainability.

**Validates: Requirements 1.1**

### Property 2: Typography Style Consistency
*For any* TextView or text-displaying component in the Layout_System, text styling should use TextAppearance styles instead of inline textSize/textColor attributes, ensuring consistent typography hierarchy.

**Validates: Requirements 1.2, 6.1, 6.2, 6.3, 6.4, 6.5**

### Property 3: Component Style Application
*For any* CardView, MaterialButton, or styled component in the Layout_System, the component should use the appropriate Widget.CalorieChase style variant, ensuring visual consistency.

**Validates: Requirements 1.3, 1.4, 1.5**

### Property 4: Spacing Increment Compliance
*For any* padding or margin value in the Layout_System, the value should be a multiple of 4dp (4, 8, 12, 16, 20, 24, etc.), ensuring consistent spacing rhythm.

**Validates: Requirements 2.1, 2.2, 2.3**

### Property 5: Touch Target Minimum Size
*For any* interactive element (button, clickable view) in the Layout_System, the minimum touch target size should be 48dp in both width and height, ensuring accessibility compliance.

**Validates: Requirements 2.5, 4.4**

### Property 6: Content Description Presence
*For any* ImageView or ImageButton in the Layout_System, a contentDescription attribute should be present (either with descriptive text or explicitly null for decorative images), ensuring accessibility.

**Validates: Requirements 4.1, 4.2, 4.3**

### Property 7: Layout Nesting Depth
*For any* layout file in the Layout_System, the view hierarchy nesting depth should not exceed 5 levels (excluding ScrollView and root containers), ensuring performance and maintainability.

**Validates: Requirements 3.1**

### Property 8: ScrollView Configuration
*For any* ScrollView in the Layout_System, it should have fillViewport and fitsSystemWindows attributes set appropriately for proper scrolling behavior and system bar handling.

**Validates: Requirements 3.2**

### Property 9: Theme Attribute Usage for Backgrounds
*For any* layout background in the Layout_System, it should use either gradient_background drawable or theme attributes (?attr/android:colorBackground, ?attr/colorSurface), ensuring dark theme consistency.

**Validates: Requirements 5.1, 5.5**

### Property 10: Elevation Consistency
*For any* elevated component (CardView, Button) in the Layout_System, elevation values should follow the standard scale (4dp for buttons, 8dp for cards, 12dp for map cards), ensuring consistent depth hierarchy.

**Validates: Requirements 5.3**

### Property 11: Button Style Consistency
*For any* primary action button in the Layout_System, it should use Widget.CalorieChase.Button.Orange or Green styles with 64dp height, ensuring consistent primary action styling.

**Validates: Requirements 2.4, 7.1**

### Property 12: Form Input Consistency
*For any* TextInputLayout in the Layout_System, it should use outline boxBackgroundMode with neon_blue for stroke and hint colors, ensuring consistent form styling.

**Validates: Requirements 11.1, 11.2, 11.3**

### Property 13: Map Card Styling
*For any* map display in the Layout_System, it should use Widget.CalorieChase.CardView.Map style with 20dp corner radius and 12dp elevation, ensuring consistent map presentation.

**Validates: Requirements 12.1, 12.3**

### Property 14: Visual Hierarchy Spacing
*For any* layout with multiple sections in the Layout_System, sections should be separated by 16-24dp margins, ensuring clear visual grouping.

**Validates: Requirements 8.1**

### Property 15: Responsive Dimension Units
*For any* dimension value in the Layout_System, it should use dp units (not px) and appropriate sizing strategies (match_parent, wrap_content, layout_weight), ensuring responsive behavior.

**Validates: Requirements 9.1, 9.2, 9.3**

## Error Handling

### Layout Validation

During the refinement process, the following validation checks will be performed:

1. **XML Syntax Validation**: Ensure all XML is well-formed and valid
2. **Resource Reference Validation**: Verify all @style, @drawable, @color references exist
3. **Attribute Validation**: Check for deprecated or incorrect attributes
4. **Build Validation**: Ensure layouts compile without errors

### Common Issues and Solutions

**Issue: Hardcoded colors**
- Solution: Replace with theme attributes from themes.xml

**Issue: Inline text styling**
- Solution: Replace with TextAppearance styles

**Issue: Missing contentDescription**
- Solution: Add descriptive text or null for decorative images

**Issue: Inconsistent spacing**
- Solution: Normalize to 4dp increments

**Issue: Deep nesting**
- Solution: Flatten hierarchy using ConstraintLayout or optimized LinearLayout

## Testing Strategy

### Manual Testing Approach

For each refined layout:

1. **Visual Inspection**: Compare before/after screenshots
2. **Interaction Testing**: Verify all interactive elements work correctly
3. **Accessibility Testing**: Use TalkBack to verify content descriptions
4. **Theme Testing**: Verify appearance in dark theme
5. **Device Testing**: Test on different screen sizes and densities

### Automated Testing

**Unit Tests:**
- Test that layouts inflate without errors
- Test that all required views are present with correct IDs
- Test that theme attributes resolve correctly

**Property-Based Tests:**
- Generate random layout configurations and verify they meet design system rules
- Test that all color values use theme attributes
- Test that all spacing values are multiples of 4dp
- Test that all interactive elements meet minimum touch target size

### Test Coverage

Each layout refinement should be verified with:
- Visual regression testing (screenshot comparison)
- Accessibility testing (content descriptions, touch targets)
- Theme consistency testing (color attributes, styles)
- Spacing consistency testing (4dp increments)

### Testing Tools

- **Android Layout Inspector**: Verify view hierarchy and attributes
- **Accessibility Scanner**: Check accessibility compliance
- **Screenshot Testing**: Compare before/after visual appearance
- **Lint**: Catch common layout issues and deprecated attributes

## Implementation Notes

### Refinement Order

Layouts will be refined in the following order to ensure logical progression:

1. **Phase 1: Foundation** (Splash, Onboarding)
   - activity_splash.xml
   - activity_onboarding.xml
   - fragment_welcome.xml
   - fragment_progress.xml
   - fragment_get_started.xml

2. **Phase 2: Authentication** (Auth)
   - activity_auth.xml

3. **Phase 3: Main Navigation** (Home, Dashboard, AI, Treasure)
   - activity_main.xml
   - fragment_home.xml
   - fragment_dashboard.xml
   - fragment_ai.xml
   - fragment_treasure.xml

4. **Phase 4: Running Features** (Running, Summary, Forms)
   - activity_running.xml
   - activity_run_summary.xml
   - activity_route_form.xml
   - activity_map_picker.xml

### Backward Compatibility

All refinements will maintain:
- Existing view IDs (for Java/Kotlin code references)
- Existing functionality (no behavioral changes)
- Existing layout structure (where possible)

### Performance Considerations

- Reduce view hierarchy depth to improve rendering performance
- Use ViewStub for conditionally displayed content
- Avoid overdraw by removing unnecessary backgrounds
- Use appropriate image scaling and caching

### Maintenance Guidelines

After refinement:
- Document any custom attributes or patterns
- Update design system documentation if new patterns emerge
- Create reusable layout includes for common patterns
- Establish code review checklist for future layout changes
