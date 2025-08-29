package com.example.nath_rapido;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class EditPlaceActivity extends AppCompatActivity {
    private EditText nameInput, locationInput, contactInput;
    private Button searchBtn, updateBtn, deleteBtn, backBtn;
    private FirebaseDatabaseHelper dbHelper;
    private String currentPlaceId = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_place);

        dbHelper = new FirebaseDatabaseHelper();

        // Initialize views
        nameInput = findViewById(R.id.nameInput);
        locationInput = findViewById(R.id.locationInput);
        contactInput = findViewById(R.id.contactInput);
        searchBtn = findViewById(R.id.searchBtn);
        updateBtn = findViewById(R.id.updateBtn);
        deleteBtn = findViewById(R.id.deleteBtn);
        backBtn = findViewById(R.id.backBtn);

        // Search place by name
        searchBtn.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Enter place name", Toast.LENGTH_SHORT).show();
                return;
            }

            dbHelper.searchPlaces(name, new FirebaseDatabaseHelper.SearchCallback() {
                @Override
                public void onSearchComplete(List<Place> matches) {
                    if (matches.isEmpty()) {
                        Toast.makeText(EditPlaceActivity.this, "Place not found", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    // Assume first match (or handle multiple if needed)
                    Place place = matches.get(0);
                    currentPlaceId = place.getId();
                    locationInput.setText(place.getLocation());
                    contactInput.setText(place.getContactNumber());
                    Toast.makeText(EditPlaceActivity.this, "Place loaded", Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onFailure(String error) {
                    Toast.makeText(EditPlaceActivity.this, "Error: " + error, Toast.LENGTH_LONG).show();
                }
            });
        });

        // Update place
        updateBtn.setOnClickListener(v -> {
            if (currentPlaceId == null) {
                Toast.makeText(this, "Search for a place first", Toast.LENGTH_SHORT).show();
                return;
            }

            String location = locationInput.getText().toString().trim();
            String contact = contactInput.getText().toString().trim();

            if (location.isEmpty() || contact.isEmpty()) {
                Toast.makeText(this, "Fill location and contact", Toast.LENGTH_SHORT).show();
                return;
            }

            Place updatedPlace = new Place(currentPlaceId, nameInput.getText().toString().trim(), location, contact);
            dbHelper.updatePlace(currentPlaceId, updatedPlace, new FirebaseDatabaseHelper.DatabaseOperationCallback() {
                @Override
                public void onSuccess() {
                    Toast.makeText(EditPlaceActivity.this, "Place updated", Toast.LENGTH_SHORT).show();
                    clearInputs();
                }

                @Override
                public void onFailure(String error) {
                    Toast.makeText(EditPlaceActivity.this, "Error: " + error, Toast.LENGTH_LONG).show();
                }
            });
        });

        // Delete place
        deleteBtn.setOnClickListener(v -> {
            if (currentPlaceId == null) {
                Toast.makeText(this, "Search for a place first", Toast.LENGTH_SHORT).show();
                return;
            }

            dbHelper.deletePlace(currentPlaceId, new FirebaseDatabaseHelper.DatabaseOperationCallback() {
                @Override
                public void onSuccess() {
                    Toast.makeText(EditPlaceActivity.this, "Place deleted", Toast.LENGTH_SHORT).show();
                    clearInputs();
                }

                @Override
                public void onFailure(String error) {
                    Toast.makeText(EditPlaceActivity.this, "Error: " + error, Toast.LENGTH_LONG).show();
                }
            });
        });

        // Back button
        backBtn.setOnClickListener(v -> finish());
    }

    private void clearInputs() {
        nameInput.setText("");
        locationInput.setText("");
        contactInput.setText("");
        currentPlaceId = null;
    }
}