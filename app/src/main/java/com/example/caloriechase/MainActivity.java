package com.example.caloriechase;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private LinearLayout navHome, navDashboard;
    private ImageView navHomeIcon, navDashboardIcon;
    private TextView navHomeText, navDashboardText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Check if onboarding is completed
        OnboardingPreferences onboardingPrefs = new OnboardingPreferences(this);
        if (!onboardingPrefs.isCompleted()) {
            // Launch onboarding activity
            Intent intent = new Intent(this, OnboardingActivity.class);
            startActivity(intent);
            finish();
            return;
        }
        
        setContentView(R.layout.activity_main);

        // Initialize views
        viewPager = findViewById(R.id.viewPager);
        navHome = findViewById(R.id.navHome);
        navDashboard = findViewById(R.id.navDashboard);
        navHomeIcon = findViewById(R.id.navHomeIcon);
        navDashboardIcon = findViewById(R.id.navDashboardIcon);
        navHomeText = findViewById(R.id.navHomeText);
        navDashboardText = findViewById(R.id.navDashboardText);

        // Setup ViewPager
        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);

        // ViewPager page change listener
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                updateBottomNav(position);
            }
        });

        // Bottom nav click listeners
        navHome.setOnClickListener(v -> viewPager.setCurrentItem(0, true));
        navDashboard.setOnClickListener(v -> viewPager.setCurrentItem(1, true));
    }

    private void updateBottomNav(int position) {
        int activeColor = ContextCompat.getColor(this, R.color.neon_orange);
        int inactiveColor = ContextCompat.getColor(this, R.color.text_secondary);

        if (position == 0) {
            // Home selected
            navHomeIcon.setColorFilter(activeColor);
            navHomeText.setTextColor(activeColor);
            navDashboardIcon.setColorFilter(inactiveColor);
            navDashboardText.setTextColor(inactiveColor);
        } else {
            // Dashboard selected
            navHomeIcon.setColorFilter(inactiveColor);
            navHomeText.setTextColor(inactiveColor);
            navDashboardIcon.setColorFilter(activeColor);
            navDashboardText.setTextColor(activeColor);
        }
    }

    private static class ViewPagerAdapter extends FragmentStateAdapter {
        public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            if (position == 0) {
                return new HomeFragment();
            } else {
                return new DashboardFragment();
            }
        }

        @Override
        public int getItemCount() {
            return 2;
        }
    }
}
