package com.example.nath_rapido;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class BookingActivity extends AppCompatActivity {
    private AutoCompleteTextView pickupAutoComplete, dropAutoComplete;
    private Button bookBtn, backBtn;
    private FirebaseDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        dbHelper = new FirebaseDatabaseHelper();

        // Initialize views
        pickupAutoComplete = findViewById(R.id.pickupAutoComplete);
        dropAutoComplete = findViewById(R.id.dropAutoComplete);
        bookBtn = findViewById(R.id.bookBtn);
        backBtn = findViewById(R.id.backBtn);

        // Load places for autocomplete
        loadPlacesForAutocomplete(pickupAutoComplete);
        loadPlacesForAutocomplete(dropAutoComplete);

        // Book ride
        bookBtn.setOnClickListener(v -> {
            String pickup = pickupAutoComplete.getText().toString().trim();
            String drop = dropAutoComplete.getText().toString().trim();

            if (pickup.isEmpty() || drop.isEmpty()) {
                Toast.makeText(this, "Select pickup and drop locations", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "Ride booked from " + pickup + " to " + drop, Toast.LENGTH_SHORT).show();
            // Implement actual booking logic here (e.g., save to Firebase)
        });

        // Back button
        backBtn.setOnClickListener(v -> finish());
    }

    private void loadPlacesForAutocomplete(AutoCompleteTextView autoComplete) {
        dbHelper.searchPlaces("", new FirebaseDatabaseHelper.SearchCallback() {
            @Override
            public void onSearchComplete(List<Place> matches) {
                List<String> placeNames = new ArrayList<>();
                for (Place place : matches) {
                    placeNames.add(place.getName());
                }
                ArrayAdapter<String> adapter = new ArrayAdapter<>(BookingActivity.this, android.R.layout.simple_dropdown_item_1line, placeNames);
                autoComplete.setAdapter(adapter);
            }

            @Override
            public void onFailure(String error) {
                Toast.makeText(BookingActivity.this, "Error loading places: " + error, Toast.LENGTH_LONG).show();
            }
        });
    }
}