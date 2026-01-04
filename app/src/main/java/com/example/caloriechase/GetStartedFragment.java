package com.example.caloriechase;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;

public class GetStartedFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_get_started, container, false);
        
        // Set up Get Started button click listener
        MaterialButton getStartedButton = view.findViewById(R.id.getStartedButton);
        getStartedButton.setOnClickListener(v -> {
            // Mark onboarding as completed
            OnboardingPreferences prefs = new OnboardingPreferences(requireContext());
            prefs.setCompleted(true);
            
            // Navigate to MainActivity
            Intent intent = new Intent(requireActivity(), MainActivity.class);
            startActivity(intent);
            
            // Finish OnboardingActivity
            requireActivity().finish();
        });
        
        return view;
    }
}
