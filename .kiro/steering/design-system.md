---
inclusion: always
---

# CalorieChase Design System Rules

This document defines the design system for the CalorieChase Android running app. Use these rules when integrating Figma designs or creating new UI components.

## 1. Design Tokens

### Color Palette

**Neon Colors (Primary Brand)**
- `neon_orange` (#FF6B35) - Primary brand color
- `neon_red` (#FF0055) - Primary variant
- `neon_green` (#00FF88) - Secondary brand color
- `neon_blue` (#00D9FF) - Secondary variant
- `neon_purple` (#B537F2) - Tertiary color

**Dark Theme Colors**
- `dark_bg` (#121212) - Main background
- `dark_surface` (#1E1E1E) - Surface/navigation background
- `dark_card` (#2A2A2A) - Card backgrounds

**Text Colors**
- `text_primary` (#FFFFFF) - Primary text
- `text_secondary` (#B0B0B0) - Secondary/muted text

**Location**: `app/src/main/res/values/colors.xml`

### Spacing & Sizing

**Standard Padding**: 20dp (main content)
**Card Margins**: 12-24dp between cards
**Button Heights**: 56-64dp
**Icon Sizes**: 24dp (nav), 48dp (action buttons), 50dp (profile)
**Corner Radius**: 16dp (cards), 20dp (map card), 28dp (buttons)
**Elevation**: 4dp (buttons), 8dp (cards), 12dp (map card)

## 2. Component Library

### CardView Styles

**Base Card**
```xml
style="@style/Widget.CalorieChase.CardView"
```
- Background: `?attr/colorSurfaceVariant`
- Elevation: 8dp
- Corner Radius: 16dp

**Colored Border Cards**
- `Widget.CalorieChase.CardView.Blue` - Blue neon stroke
- `Widget.CalorieChase.CardView.Orange` - Orange neon stroke
- `Widget.CalorieChase.CardView.Red` - Red neon stroke
- `Widget.CalorieChase.CardView.Green` - Green neon stroke
- All have 2dp stroke width

**Map Card**
```xml
style="@style/Widget.CalorieChase.CardView.Map"
```
- Corner Radius: 20dp
- Elevation: 12dp

### Button Styles

**Base Button**
```xml
style="@style/Widget.CalorieChase.Button"
```
- Corner Radius: 28dp (fully rounded)
- Text: Not all caps
- Text Color: `?attr/colorOnSecondary`

**Colored Buttons**
- `Widget.CalorieChase.Button.Orange` - Orange background
- `Widget.CalorieChase.Button.Green` - Green background

### Text Styles

**Headlines**
```xml
android:textAppearance="@style/TextAppearance.CalorieChase.Headline"
```
- Based on Material3 HeadlineMedium
- Color: `?attr/colorOnBackground`

**Titles**
```xml
android:textAppearance="@style/TextAppearance.CalorieChase.Title"
```
- Based on Material3 TitleLarge
- Color: `?attr/colorOnBackground`

**Body Text**
```xml
android:textAppearance="@style/TextAppearance.CalorieChase.Body"
```
- Based on Material3 BodyMedium
- Color: `?attr/colorOnSurfaceVariant`

**Stat Text (with color variants)**
- `TextAppearance.CalorieChase.Stat.Blue`
- `TextAppearance.CalorieChase.Stat.Orange`
- `TextAppearance.CalorieChase.Stat.Red`
- `TextAppearance.CalorieChase.Stat.Green`

### Icon Styles

**Icon Tints**
- `Widget.CalorieChase.Icon.Blue`
- `Widget.CalorieChase.Icon.Orange`
- `Widget.CalorieChase.Icon.Red`
- `Widget.CalorieChase.Icon.Green`

## 3. Framework & Architecture

**UI Framework**: Android Native (XML Layouts)
**Material Design**: Material3 (Theme.Material3.Dark.NoActionBar)
**Min SDK**: 24 (Android 7.0)
**Target SDK**: 36

**Key Dependencies**:
- Google Maps SDK
- Material Components
- ViewPager2 for navigation

## 4. Asset Management

**Drawable Location**: `app/src/main/res/drawable/`

**Icon Assets**:
- `home.png`, `dashboard.png` - Navigation icons
- `user.png` - Profile icon
- `step.png`, `calorie.png`, `distance.png` - Stat icons
- `running.png`, `map.png`, `treasure.png` - Feature icons

**Background Drawables**:
- `profile_circle_bg_neon.xml` - Neon orange circular background
- `round_button_bg.xml` - White circular button
- `round_button_bg_blue.xml` - Blue neon circular button
- `round_button_bg_red.xml` - Red neon circular button

## 5. Layout Patterns

### Navigation Structure
- Bottom navigation bar (70dp height)
- ViewPager2 for swipeable tabs
- Custom navigation items with icon + text

### Screen Layout
- ScrollView with LinearLayout for vertical content
- 20dp padding on main content
- Profile section at top with circular avatar
- Map card as prominent feature (400dp height)
- Action buttons at bottom

### Common Patterns
```xml
<!-- Profile Header -->
<LinearLayout orientation="horizontal" with ImageView + TextViews>

<!-- Map Container -->
<CardView style="Map" with fragment inside>

<!-- Action Buttons -->
<MaterialButton with full width and appropriate style>
```

## 6. Figma Integration Guidelines

When converting Figma designs to Android XML:

1. **Colors**: Map Figma colors to existing neon palette or dark theme colors
2. **Typography**: Use TextAppearance styles, not hardcoded sizes
3. **Spacing**: Use dp units, prefer 4dp increments (8, 12, 16, 20, 24)
4. **Cards**: Always use Widget.CalorieChase.CardView styles
5. **Buttons**: Use MaterialButton with CalorieChase button styles
6. **Icons**: Store in drawable/, use appropriate tint styles
7. **Layouts**: Prefer LinearLayout/ConstraintLayout, avoid deep nesting
8. **Theme Attributes**: Use `?attr/` references for colors, not hardcoded values

## 7. Project Structure

```
app/src/main/
├── java/com/example/caloriechase/  # Java/Kotlin source
├── res/
│   ├── drawable/                    # Icons and drawable resources
│   ├── layout/                      # XML layouts
│   │   ├── activity_main.xml       # Main activity with bottom nav
│   │   ├── fragment_home.xml       # Home screen with map
│   │   └── fragment_dashboard.xml  # Dashboard screen
│   ├── values/
│   │   ├── colors.xml              # Color definitions
│   │   ├── themes.xml              # Theme and style definitions
│   │   └── strings.xml             # String resources
│   └── values-night/
│       └── themes.xml              # Dark theme (same as base)
└── AndroidManifest.xml
```

## 8. Best Practices

- Always use theme attributes (`?attr/`) over direct color references
- Maintain consistent neon accent colors across features
- Keep dark theme as default (no light theme)
- Use Material3 components as base, extend with custom styles
- Ensure 48dp minimum touch targets for accessibility
- Use content descriptions for all ImageViews
- Test on various screen sizes (use match_parent/wrap_content appropriately)
