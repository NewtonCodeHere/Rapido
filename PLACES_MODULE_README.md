# Places Management Module

This module provides comprehensive place management functionality for the Nath_Rapido Android application with Firebase integration.

## Features

### 1. Add New Places
- Add places with detailed information including:
  - Place name
  - Address
  - Category (e.g., Restaurant, Hotel, Shop)
  - Description
  - Phone number
  - Website (optional)
  - GPS coordinates (latitude/longitude)

### 2. Update Place Details
- Edit existing place information
- All fields can be modified
- Changes are saved to Firebase in real-time

### 3. Search Places
- **Exact Search**: Find places by exact name match
- **Similar Search**: Find places by category and description
- **Real-time Search**: Search as you type (minimum 2 characters)
- **All Places View**: Browse all places when no search query is entered

## Database Structure

The places are stored in Firebase Realtime Database under the `places` node with the following structure:

```json
{
  "places": {
    "place_id": {
      "id": "place_id",
      "name": "Place Name",
      "address": "Full Address",
      "description": "Place description",
      "category": "Category",
      "latitude": 12.3456,
      "longitude": 78.9012,
      "phoneNumber": "+1234567890",
      "website": "https://example.com",
      "imageUrl": "image_url",
      "timestamp": 1234567890
    }
  }
}
```

## User Interface

### Main Screen
- Added "Places Management" button to the main activity
- Green button to distinguish from other navigation options

### Places Activity
- **Tab Layout**: Two tabs for different functionalities
  - **Add/Edit Tab**: Form for adding and editing places
  - **Search Tab**: Search interface with results list

### Search Results
- **Card Layout**: Each place displayed in a clean card format
- **Action Buttons**: Edit and delete buttons for each place
- **Detailed View**: Click on a place to see full details
- **Empty State**: Helpful message when no places are found

## Technical Implementation

### Key Classes

1. **Place.java**: Data model class for place information
2. **PlacesFirebaseHelper.java**: Firebase operations handler
3. **PlacesActivity.java**: Main activity with tab layout
4. **AddPlaceFragment.java**: Fragment for add/edit functionality
5. **SearchPlacesFragment.java**: Fragment for search functionality
6. **PlacesAdapter.java**: RecyclerView adapter for displaying places

### Firebase Operations

- **Add Place**: Creates new place with auto-generated ID
- **Update Place**: Updates existing place by ID
- **Search Places**: Searches by name, category, and description
- **Delete Place**: Removes place from database
- **Get All Places**: Retrieves all places for browsing

### Search Algorithm

1. **Primary Search**: Searches by place name (case-insensitive)
2. **Secondary Search**: Searches by category for similar places
3. **Deduplication**: Ensures no duplicate results
4. **Real-time**: Updates results as user types

## Usage Instructions

### Adding a Place
1. Navigate to "Places Management" from main screen
2. Go to "Add/Edit" tab
3. Fill in required fields (name, address, category, description)
4. Optionally add phone, website, and coordinates
5. Click "Save" to add to Firebase

### Searching Places
1. Go to "Search" tab
2. Type in search box (minimum 2 characters)
3. Results appear automatically
4. Click on a place to view details
5. Use edit/delete buttons for actions

### Editing a Place
1. Find the place in search results
2. Click edit button or place name
3. Form will be populated with current data
4. Make changes and save

### Deleting a Place
1. Find the place in search results
2. Click delete button
3. Confirm deletion in dialog
4. Place is removed from Firebase

## Dependencies

The module requires the following dependencies:
- Firebase Database
- ViewPager2 for tab navigation
- RecyclerView for list display
- Material Design components

## Error Handling

- Network connectivity issues
- Firebase authentication errors
- Invalid input validation
- Database operation failures

All errors are displayed to the user via Toast messages for better user experience. 