package com.example.nath_rapido;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FirebaseDatabaseHelper {
    private DatabaseReference placesRef;

    public FirebaseDatabaseHelper() {
        placesRef = FirebaseDatabase.getInstance().getReference("places");
    }

    // Add a new place
    public void addPlace(Place place, DatabaseOperationCallback callback) {
        String placeId = UUID.randomUUID().toString();
        place.setId(placeId);
        placesRef.child(placeId).setValue(place)
                .addOnSuccessListener(aVoid -> callback.onSuccess())
                .addOnFailureListener(e -> callback.onFailure(e.getMessage()));
    }

    // Update place by ID
    public void updatePlace(String placeId, Place updatedPlace, DatabaseOperationCallback callback) {
        updatedPlace.setId(placeId);
        placesRef.child(placeId).setValue(updatedPlace)
                .addOnSuccessListener(aVoid -> callback.onSuccess())
                .addOnFailureListener(e -> callback.onFailure(e.getMessage()));
    }

    // Delete place by ID
    public void deletePlace(String placeId, DatabaseOperationCallback callback) {
        placesRef.child(placeId).removeValue()
                .addOnSuccessListener(aVoid -> callback.onSuccess())
                .addOnFailureListener(e -> callback.onFailure(e.getMessage()));
    }

    // Search places by name
    public void searchPlaces(String query, SearchCallback callback) {
        placesRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                List<Place> matches = new ArrayList<>();
                String queryLower = query.toLowerCase();

                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Place place = snapshot.getValue(Place.class);
                    if (place != null) {
                        String nameLower = place.getName().toLowerCase();
                        if (nameLower.contains(queryLower)) {
                            matches.add(place);
                        }
                    }
                }

                callback.onSearchComplete(matches);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                callback.onFailure(databaseError.getMessage());
            }
        });
    }

    // Callback interfaces
    public interface DatabaseOperationCallback {
        void onSuccess();
        void onFailure(String error);
    }

    public interface SearchCallback {
        void onSearchComplete(List<Place> matches);
        void onFailure(String error);
    }
}