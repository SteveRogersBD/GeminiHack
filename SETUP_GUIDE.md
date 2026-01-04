# CalorieChase Setup Guide

## What's Been Created

### Main Components:
1. **MainActivity** - Main activity with ViewPager2 for tab navigation
2. **HomeFragment** - Home screen with profile, welcome message, and floating map
3. **DashboardFragment** - Dashboard with stats cards (distance, coins, calories, runs)
4. **Custom Bottom Navigation** - Two tabs: Home and Dashboard

### Features Implemented:
- ✅ Two-tab navigation (Home & Dashboard)
- ✅ Profile icon and welcome message on Home
- ✅ Floating map card with Google Maps integration
- ✅ User location tracking
- ✅ Custom bottom navigation bar
- ✅ Status bar visible (no top app bar)
- ✅ Generate Route button
- ✅ Start Run button
- ✅ Dashboard with stat cards

## Setup Steps

### 1. Get Google Maps API Key
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select existing
3. Enable "Maps SDK for Android"
4. Create credentials (API Key)
5. Copy your API key

### 2. Add API Key to Project
Open `app/src/main/AndroidManifest.xml` and replace:
```xml
android:value="YOUR_GOOGLE_MAPS_API_KEY"
```
with your actual API key.

### 3. Sync Gradle
Run: `./gradlew build` or sync in Android Studio

### 4. Run the App
- Connect device or start emulator
- Make sure location services are enabled
- Grant location permissions when prompted

## Next Steps

### To Customize:
1. **User Name**: Update `HomeFragment.java` line 52 to fetch from backend
2. **Profile Icon**: Replace with actual user profile image
3. **Route Generation**: Implement in `HomeFragment.java` generateRouteButton click
4. **Start Run**: Implement run tracking logic
5. **Dashboard Data**: Connect to backend API in `DashboardFragment.java`

### TODO Features:
- [ ] Backend API integration
- [ ] Route generation algorithm
- [ ] Coin placement on map
- [ ] Run tracking service
- [ ] Calorie calculation
- [ ] Run history adapter
- [ ] Authentication screens

## File Structure
```
app/src/main/
├── java/com/example/caloriechase/
│   ├── MainActivity.java
│   ├── HomeFragment.java
│   └── DashboardFragment.java
├── res/
│   ├── layout/
│   │   ├── activity_main.xml
│   │   ├── fragment_home.xml
│   │   └── fragment_dashboard.xml
│   └── drawable/
│       ├── profile_circle_bg.xml
│       └── round_button_bg.xml
└── AndroidManifest.xml
```
