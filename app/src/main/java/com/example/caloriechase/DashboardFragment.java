package com.example.caloriechase;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class DashboardFragment extends Fragment {

    private TextView totalDistanceText, totalCoinsText, totalCaloriesText, totalRunsText;
    private RecyclerView recentRunsRecyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        // Initialize views
        totalDistanceText = view.findViewById(R.id.totalDistanceText);
        totalCoinsText = view.findViewById(R.id.totalCoinsText);
        totalCaloriesText = view.findViewById(R.id.totalCaloriesText);
        totalRunsText = view.findViewById(R.id.totalRunsText);
        recentRunsRecyclerView = view.findViewById(R.id.recentRunsRecyclerView);

        // Setup RecyclerView
        recentRunsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        
        // TODO: Load data from backend and update UI
        loadDashboardData();

        return view;
    }

    private void loadDashboardData() {
        // TODO: Fetch data from backend/local storage
        // For now, showing placeholder data
        totalDistanceText.setText("0 km");
        totalCoinsText.setText("0");
        totalCaloriesText.setText("0 kcal");
        totalRunsText.setText("0");
    }
}
