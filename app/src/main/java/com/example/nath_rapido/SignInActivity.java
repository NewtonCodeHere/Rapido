package com.example.nath_rapido;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignInActivity extends AppCompatActivity {

    private EditText emailField, passwordField;
    private Button signInButton;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        dbHelper = new DatabaseHelper(this);
        emailField = findViewById(R.id.emailField);
        passwordField = findViewById(R.id.passwordField);
        signInButton = findViewById(R.id.signInButton);

        signInButton.setOnClickListener(v -> {
            String email = emailField.getText().toString().trim();
            String password = passwordField.getText().toString().trim();

            if (validateFields(email, password)) {
                if (dbHelper.validateUser(email, password)) {
                    Toast.makeText(this, "Sign In Successful", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(SignInActivity.this, BookingActivity.class);
                    // Optionally pass user details to DisplayActivity
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private boolean validateFields(String email, String password) {
        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailField.setError("Enter a valid email");
            return false;
        }

        if (password.isEmpty() || password.length() < 8) {
            passwordField.setError("Enter a valid password (minimum 8 characters)");
            return false;
        }

        return true;
    }
}