# Firebase Realtime Database Setup Guide

## 🔧 **Step 1: Create Firebase Realtime Database**

1. **Go to Firebase Console**: https://console.firebase.google.com/project/rapido-99f9f

2. **Click "Realtime Database"** in the left sidebar

3. **Click "Create Database"** if it doesn't exist

4. **Choose Security Rules**:
   - Select **"Start in test mode"** for development
   - Click **"Next"**

5. **Choose Location**:
   - Select the closest region to your users
   - Click **"Done"**

## 🔒 **Step 2: Set Database Rules**

1. **In Realtime Database**, click the **"Rules"** tab

2. **Replace the rules** with:
```json
{
  "rules": {
    "places": {
      ".read": true,
      ".write": true
    },
    "test_places": {
      ".read": true,
      ".write": true
    },
    "debug_places": {
      ".read": true,
      ".write": true
    },
    ".read": true,
    ".write": true
  }
}
```

3. **Click "Publish"**

## 🧪 **Step 3: Test the Connection**

1. **Run your Android app**
2. **Click "Debug Firebase Issues"** button
3. **Check the debug output** on screen
4. **Look for these messages**:
   - ✅ "Firebase Database instance created"
   - ✅ "Connection Status: CONNECTED"
   - ✅ "Simple data write successful!"
   - ✅ "Place object write successful!"

## 🔍 **Step 4: Check Firebase Console**

1. **Go to**: https://console.firebase.google.com/project/rapido-99f9f/realtime-database
2. **Look for data** in these paths:
   - `/test_places/`
   - `/debug_places/`
   - `/places/`

## ❌ **Common Issues & Solutions**

### **Issue 1: "Permission denied"**
- **Solution**: Make sure database rules allow read/write access

### **Issue 2: "Database not found"**
- **Solution**: Create the Realtime Database in Firebase Console

### **Issue 3: "Network error"**
- **Solution**: Check internet connection and try again

### **Issue 4: "Authentication required"**
- **Solution**: Set database rules to allow anonymous access for testing

## 📱 **Testing Your App**

1. **Run the app**
2. **Click "Debug Firebase Issues"**
3. **Check the debug output**
4. **If successful, try "Places Management"**
5. **Add a test place**
6. **Check Firebase Console** to see the data

## 🔗 **Useful Links**

- **Firebase Console**: https://console.firebase.google.com/project/rapido-99f9f
- **Realtime Database**: https://console.firebase.google.com/project/rapido-99f9f/realtime-database
- **Database Rules**: https://console.firebase.google.com/project/rapido-99f9f/realtime-database/rules 