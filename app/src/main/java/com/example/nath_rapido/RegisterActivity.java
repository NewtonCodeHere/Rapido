package com.example.nath_rapido;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class RegisterActivity extends AppCompatActivity {

    private EditText nameField, phoneField, emailField, passwordField, dobField, emergencyField;
    private Spinner citySpinner, vehicleSpinner;
    private RadioGroup genderGroup;
    private CheckBox termsBox;
    private ProgressBar passwordStrengthBar;
    private Button submitBtn;
    private DatabaseHelper dbHelper;
    private static final int SMS_PERMISSION_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize DatabaseHelper
        dbHelper = new DatabaseHelper(this);

        // Initialize UI components
        nameField = findViewById(R.id.nameField);
        phoneField = findViewById(R.id.phoneField);
        emailField = findViewById(R.id.emailField);
        passwordField = findViewById(R.id.passwordField);
        dobField = findViewById(R.id.dobField);
        emergencyField = findViewById(R.id.emergencyField);
        citySpinner = findViewById(R.id.citySpinner);
        vehicleSpinner = findViewById(R.id.vehicleSpinner);
        genderGroup = findViewById(R.id.genderGroup);
        termsBox = findViewById(R.id.termsBox);
        passwordStrengthBar = findViewById(R.id.passwordStrengthBar);
        submitBtn = findViewById(R.id.submitBtn);

        // Set up spinners
        ArrayAdapter<CharSequence> cityAdapter = ArrayAdapter.createFromResource(this,
                R.array.cities, android.R.layout.simple_spinner_item);
        cityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        citySpinner.setAdapter(cityAdapter);

        ArrayAdapter<CharSequence> vehicleAdapter = ArrayAdapter.createFromResource(this,
                R.array.vehicles, android.R.layout.simple_spinner_item);
        vehicleAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        vehicleSpinner.setAdapter(vehicleAdapter);

        // Password strength listener
        passwordField.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                int strength = calculatePasswordStrength(s.toString());
                passwordStrengthBar.setProgress(strength);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Submit button click listener
        submitBtn.setOnClickListener(v -> {
            if (validateFields()) {
                // Get form data
                String name = nameField.getText().toString().trim();
                String phone = phoneField.getText().toString().trim();
                String email = emailField.getText().toString().trim();
                String password = passwordField.getText().toString().trim();
                String gender = getSelectedGender();
                String dob = dobField.getText().toString().trim();
                String city = citySpinner.getSelectedItem().toString();
                String vehicle = vehicleSpinner.getSelectedItem().toString();
                String emergency = emergencyField.getText().toString().trim();

                // Insert user into database
                boolean isInserted = dbHelper.addUser(name, phone, email, gender, dob, city, vehicle, emergency, password);

                if (isInserted) {
                    // Send SMS
                    sendRegistrationSMS(phone);
                    // Navigate to SignInActivity
                    Intent intent = new Intent(RegisterActivity.this, SignInActivity.class);
                    startActivity(intent);
                    Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();
                    finish(); // Close RegisterActivity
                } else {
                    Toast.makeText(this, "Registration Failed: Email already exists", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private int calculatePasswordStrength(String password) {
        int score = 0;
        if (password.length() >= 8) score += 25;
        if (password.matches(".*[A-Z].*")) score += 15;
        if (password.matches(".*[a-z].*")) score += 15;
        if (password.matches(".*\\d.*")) score += 15;
        if (password.matches(".*[@#$%^&+=!].*")) score += 30;
        if (score > 100) score = 100;
        return score;
    }

    private String getSelectedGender() {
        int id = genderGroup.getCheckedRadioButtonId();
        if (id != -1) {
            return ((RadioButton) findViewById(id)).getText().toString();
        }
        return "Not Selected";
    }

    private boolean validateFields() {
        String name = nameField.getText().toString().trim();
        String phone = phoneField.getText().toString().trim();
        String email = emailField.getText().toString().trim();
        String password = passwordField.getText().toString().trim();
        String dob = dobField.getText().toString().trim();
        String emergency = emergencyField.getText().toString().trim();

        // Validate name
        if (name.isEmpty() || !name.matches("[a-zA-Z ]+")) {
            nameField.setError("Enter a valid name (letters and spaces only)");
            return false;
        }

        // Validate phone
        if (!phone.matches("\\d{10}")) {
            phoneField.setError("Enter a valid 10-digit phone number");
            return false;
        }

        // Validate email
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailField.setError("Enter a valid email address");
            return false;
        }

        // Validate password
        if (password.length() < 8) {
            passwordField.setError("Password must be at least 8 characters");
            return false;
        }

        // Validate DOB (basic format check: DD/MM/YYYY)
        if (!dob.matches("\\d{2}/\\d{2}/\\d{4}")) {
            dobField.setError("Enter a valid date of birth (DD/MM/YYYY)");
            return false;
        }

        // Validate emergency contact
        if (!emergency.matches("\\d{10}")) {
            emergencyField.setError("Enter a valid 10-digit emergency contact number");
            return false;
        }

        // Validate terms checkbox
        if (!termsBox.isChecked()) {
            Toast.makeText(this, "Please accept the terms and conditions", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private void sendRegistrationSMS(String phone) {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.SEND_SMS}, SMS_PERMISSION_CODE);
        } else {
            try {
                SmsManager smsManager = SmsManager.getDefault();
                String message = "Welcome to Rapido! Your registration was successful.";
                smsManager.sendTextMessage(phone, null, message, null, null);
                Toast.makeText(this, "SMS sent to " + phone, Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "Failed to send SMS: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == SMS_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                String phone = phoneField.getText().toString().trim();
                sendRegistrationSMS(phone);
            } else {
                Toast.makeText(this, "SMS permission denied", Toast.LENGTH_LONG).show();
            }
        }
    }
}