package com.example.caloriechase;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class OnboardingActivity extends AppCompatActivity {
    private ViewPager2 viewPager;
    private OnboardingAdapter adapter;
    private TabLayout pageIndicator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Check if onboarding is already completed
        if (isOnboardingCompleted()) {
            navigateToMainActivity();
            return;
        }
        
        setContentView(R.layout.activity_onboarding);
        
        setupViewPager();
        setupPageIndicator();
    }

    private void setupViewPager() {
        viewPager = findViewById(R.id.viewPager);
        adapter = new OnboardingAdapter(this);
        viewPager.setAdapter(adapter);
        
        // Enable swipe navigation (enabled by default, but explicitly set for clarity)
        viewPager.setUserInputEnabled(true);
        
        // Add page change callback to enforce boundary checks
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                
                // Enforce boundaries when scroll state changes
                if (state == ViewPager2.SCROLL_STATE_IDLE) {
                    int currentItem = viewPager.getCurrentItem();
                    
                    // Prevent going before first screen
                    if (currentItem < 0) {
                        viewPager.setCurrentItem(0, false);
                    }
                    
                    // Prevent going beyond last screen
                    if (currentItem >= adapter.getItemCount()) {
                        viewPager.setCurrentItem(adapter.getItemCount() - 1, false);
                    }
                }
            }
        });
    }

    private void setupPageIndicator() {
        pageIndicator = findViewById(R.id.pageIndicator);
        
        // Connect TabLayout with ViewPager2
        new TabLayoutMediator(pageIndicator, viewPager,
                (tab, position) -> {
                    // Empty - we just want dots, no text
                }
        ).attach();
    }

    private boolean isOnboardingCompleted() {
        OnboardingPreferences prefs = new OnboardingPreferences(this);
        return prefs.isCompleted();
    }

    public void markOnboardingCompleted() {
        OnboardingPreferences prefs = new OnboardingPreferences(this);
        prefs.setCompleted(true);
    }

    public void navigateToMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
