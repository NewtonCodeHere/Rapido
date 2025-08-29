package com.example.nath_rapido;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddPlaceActivity extends AppCompatActivity {
    private EditText nameInput, locationInput, contactInput;
    private Button addBtn, backBtn;
    private FirebaseDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_place);

        dbHelper = new FirebaseDatabaseHelper();

        // Initialize views
        nameInput = findViewById(R.id.nameInput);
        locationInput = findViewById(R.id.locationInput);
        contactInput = findViewById(R.id.contactInput);
        addBtn = findViewById(R.id.addBtn);
        backBtn = findViewById(R.id.backBtn);

        // Add place
        addBtn.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String location = locationInput.getText().toString().trim();
            String contact = contactInput.getText().toString().trim();

            if (name.isEmpty() || location.isEmpty() || contact.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Place place = new Place(null, name, location, contact);
            dbHelper.addPlace(place, new FirebaseDatabaseHelper.DatabaseOperationCallback() {
                @Override
                public void onSuccess() {
                    Toast.makeText(AddPlaceActivity.this, "Place added successfully", Toast.LENGTH_SHORT).show();
                    clearInputs();
                }

                @Override
                public void onFailure(String error) {
                    Toast.makeText(AddPlaceActivity.this, "Error adding place: " + error, Toast.LENGTH_LONG).show();
                }
            });
        });

        // Back button
        backBtn.setOnClickListener(v -> {
            startActivity(new Intent(AddPlaceActivity.this, MainActivity.class));
            finish();
        });
    }

    private void clearInputs() {
        nameInput.setText("");
        locationInput.setText("");
        contactInput.setText("");
    }
}