package com.example.caloriechase;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.slider.Slider;
import com.google.android.material.textfield.TextInputEditText;

public class RouteFormActivity extends AppCompatActivity {

    private static final int MAP_PICKER_REQUEST_CODE = 1001;

    private Slider distanceSlider;
    private TextView distanceValue;
    private LinearLayout startingPointButton;
    private TextView startingPointText;
    private TextView startingPointAddress;
    private TextInputEditText promptEditText;
    private MaterialButton startButton;
    private ImageButton backButton;

    private double selectedLatitude = 0.0;
    private double selectedLongitude = 0.0;
    private String selectedAddress = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_form);

        // Initialize views
        distanceSlider = findViewById(R.id.distanceSlider);
        distanceValue = findViewById(R.id.distanceValue);
        startingPointButton = findViewById(R.id.startingPointButton);
        startingPointText = findViewById(R.id.startingPointText);
        startingPointAddress = findViewById(R.id.startingPointAddress);
        promptEditText = findViewById(R.id.promptEditText);
        startButton = findViewById(R.id.startButton);
        backButton = findViewById(R.id.backButton);

        // Distance slider listener
        distanceSlider.addOnChangeListener((slider, value, fromUser) -> {
            distanceValue.setText(String.format("%.1f km", value));
        });

        // Starting point button click
        startingPointButton.setOnClickListener(v -> {
            Intent intent = new Intent(RouteFormActivity.this, MapPickerActivity.class);
            startActivityForResult(intent, MAP_PICKER_REQUEST_CODE);
        });

        // Start button click
        startButton.setOnClickListener(v -> {
            if (validateForm()) {
                startRoute();
            }
        });

        // Back button click
        backButton.setOnClickListener(v -> finish());
    }

    private boolean validateForm() {
        if (selectedLatitude == 0.0 && selectedLongitude == 0.0) {
            Toast.makeText(this, "Please select a starting point", Toast.LENGTH_SHORT).show();
            return false;
        }

        String prompt = promptEditText.getText() != null ? promptEditText.getText().toString().trim() : "";
        if (prompt.isEmpty()) {
            Toast.makeText(this, "Please describe your route preferences", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private void startRoute() {
        float distance = distanceSlider.getValue();
        String prompt = promptEditText.getText() != null ? promptEditText.getText().toString() : "";

        // TODO: Implement route generation with these parameters:
        // - distance
        // - selectedLatitude, selectedLongitude
        // - prompt

        Toast.makeText(this, "Starting route generation...", Toast.LENGTH_SHORT).show();
        
        // For now, just show the values
        String message = String.format("Distance: %.1f km\nLocation: %.6f, %.6f\nPrompt: %s",
                distance, selectedLatitude, selectedLongitude, prompt);
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();

        // TODO: Navigate to running activity or show generated route
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == MAP_PICKER_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            selectedLatitude = data.getDoubleExtra("latitude", 0.0);
            selectedLongitude = data.getDoubleExtra("longitude", 0.0);
            selectedAddress = data.getStringExtra("address");

            if (selectedAddress != null && !selectedAddress.isEmpty()) {
                startingPointText.setText("Selected Location");
                startingPointAddress.setText(selectedAddress);
            } else {
                startingPointText.setText("Selected Location");
                startingPointAddress.setText(String.format("%.6f, %.6f", selectedLatitude, selectedLongitude));
            }
        }
    }
}
