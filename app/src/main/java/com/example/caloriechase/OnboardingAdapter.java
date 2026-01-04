package com.example.caloriechase;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class OnboardingAdapter extends FragmentStateAdapter {
    private static final int NUM_SCREENS = 5;

    public OnboardingAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Return appropriate fragment based on position
        switch (position) {
            case 0:
                return new WelcomeFragment();
            case 1:
                return new TreasureFragment();
            case 2:
                return new ProgressFragment();
            case 3:
                return new AIFragment();
            case 4:
                return new GetStartedFragment();
            default:
                throw new IllegalArgumentException("Invalid position: " + position);
        }
    }

    @Override
    public int getItemCount() {
        return NUM_SCREENS;
    }
}
