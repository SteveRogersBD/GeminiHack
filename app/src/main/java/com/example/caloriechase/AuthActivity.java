package com.example.caloriechase;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class AuthActivity extends AppCompatActivity {

    private TextView loginTab;
    private TextView registerTab;
    private TextView subtitleText;
    private TextView forgotPasswordText;
    private TextInputLayout usernameLayout;
    private TextInputLayout emailLayout;
    private TextInputLayout passwordLayout;
    private TextInputEditText usernameEditText;
    private TextInputEditText emailEditText;
    private TextInputEditText passwordEditText;
    private MaterialButton submitButton;
    private ImageButton googleButton;
    private ImageButton facebookButton;

    private boolean isLoginMode = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        // Initialize views
        loginTab = findViewById(R.id.loginTab);
        registerTab = findViewById(R.id.registerTab);
        subtitleText = findViewById(R.id.subtitleText);
        forgotPasswordText = findViewById(R.id.forgotPasswordText);
        usernameLayout = findViewById(R.id.usernameLayout);
        emailLayout = findViewById(R.id.emailLayout);
        passwordLayout = findViewById(R.id.passwordLayout);
        usernameEditText = findViewById(R.id.usernameEditText);
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        submitButton = findViewById(R.id.submitButton);
        googleButton = findViewById(R.id.googleButton);
        facebookButton = findViewById(R.id.facebookButton);

        // Tab click listeners
        loginTab.setOnClickListener(v -> switchToLogin());
        registerTab.setOnClickListener(v -> switchToRegister());

        // Submit button click
        submitButton.setOnClickListener(v -> handleSubmit());

        // Forgot password click
        forgotPasswordText.setOnClickListener(v -> {
            Toast.makeText(this, "Forgot password clicked", Toast.LENGTH_SHORT).show();
            // TODO: Implement forgot password
        });

        // Social login buttons
        googleButton.setOnClickListener(v -> {
            Toast.makeText(this, "Google login clicked", Toast.LENGTH_SHORT).show();
            // TODO: Implement Google login
        });

        facebookButton.setOnClickListener(v -> {
            Toast.makeText(this, "Facebook login clicked", Toast.LENGTH_SHORT).show();
            // TODO: Implement Facebook login
        });
    }

    private void switchToLogin() {
        isLoginMode = true;
        
        // Update tab styling
        loginTab.setBackgroundResource(R.drawable.calendar_day_bg_selected);
        loginTab.setTextColor(getResources().getColor(R.color.neon_green, null));
        registerTab.setBackgroundResource(R.drawable.calendar_day_bg);
        registerTab.setTextColor(getResources().getColor(R.color.text_secondary, null));

        // Update UI
        subtitleText.setText("Welcome back!");
        usernameLayout.setVisibility(View.GONE);
        forgotPasswordText.setVisibility(View.VISIBLE);
        submitButton.setText("Login");

        // Clear fields
        clearFields();
    }

    private void switchToRegister() {
        isLoginMode = false;
        
        // Update tab styling
        registerTab.setBackgroundResource(R.drawable.calendar_day_bg_selected);
        registerTab.setTextColor(getResources().getColor(R.color.neon_green, null));
        loginTab.setBackgroundResource(R.drawable.calendar_day_bg);
        loginTab.setTextColor(getResources().getColor(R.color.text_secondary, null));

        // Update UI
        subtitleText.setText("Create your account");
        usernameLayout.setVisibility(View.VISIBLE);
        forgotPasswordText.setVisibility(View.GONE);
        submitButton.setText("Register");

        // Clear fields
        clearFields();
    }

    private void clearFields() {
        if (usernameEditText != null) usernameEditText.setText("");
        if (emailEditText != null) emailEditText.setText("");
        if (passwordEditText != null) passwordEditText.setText("");
        
        // Clear errors
        usernameLayout.setError(null);
        emailLayout.setError(null);
        passwordLayout.setError(null);
    }

    private void handleSubmit() {
        if (isLoginMode) {
            handleLogin();
        } else {
            handleRegister();
        }
    }

    private void handleLogin() {
        String email = emailEditText.getText() != null ? emailEditText.getText().toString().trim() : "";
        String password = passwordEditText.getText() != null ? passwordEditText.getText().toString() : "";

        // Validate
        boolean isValid = true;

        if (email.isEmpty()) {
            emailLayout.setError("Email is required");
            isValid = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailLayout.setError("Invalid email format");
            isValid = false;
        } else {
            emailLayout.setError(null);
        }

        if (password.isEmpty()) {
            passwordLayout.setError("Password is required");
            isValid = false;
        } else if (password.length() < 6) {
            passwordLayout.setError("Password must be at least 6 characters");
            isValid = false;
        } else {
            passwordLayout.setError(null);
        }

        if (!isValid) return;

        // TODO: Implement actual login logic
        Toast.makeText(this, "Logging in...", Toast.LENGTH_SHORT).show();
        
        // For now, just navigate to main activity
        navigateToMain();
    }

    private void handleRegister() {
        String username = usernameEditText.getText() != null ? usernameEditText.getText().toString().trim() : "";
        String email = emailEditText.getText() != null ? emailEditText.getText().toString().trim() : "";
        String password = passwordEditText.getText() != null ? passwordEditText.getText().toString() : "";

        // Validate
        boolean isValid = true;

        if (username.isEmpty()) {
            usernameLayout.setError("Username is required");
            isValid = false;
        } else if (username.length() < 3) {
            usernameLayout.setError("Username must be at least 3 characters");
            isValid = false;
        } else {
            usernameLayout.setError(null);
        }

        if (email.isEmpty()) {
            emailLayout.setError("Email is required");
            isValid = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailLayout.setError("Invalid email format");
            isValid = false;
        } else {
            emailLayout.setError(null);
        }

        if (password.isEmpty()) {
            passwordLayout.setError("Password is required");
            isValid = false;
        } else if (password.length() < 6) {
            passwordLayout.setError("Password must be at least 6 characters");
            isValid = false;
        } else {
            passwordLayout.setError(null);
        }

        if (!isValid) return;

        // TODO: Implement actual registration logic
        Toast.makeText(this, "Registering...", Toast.LENGTH_SHORT).show();
        
        // For now, just navigate to main activity
        navigateToMain();
    }

    private void navigateToMain() {
        Intent intent = new Intent(AuthActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
