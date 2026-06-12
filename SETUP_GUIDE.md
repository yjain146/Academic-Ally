# Firebase Setup Guide - Academic Ally

This guide will help you set up Firebase for the Academic Ally app.

## Quick Checklist
- [ ] Create Firebase project
- [ ] Enable Authentication (Email & Google)
- [ ] Enable Firestore Database
- [ ] Download google-services.json
- [ ] Place google-services.json in app/ folder
- [ ] Build and run the app

---

## Step-by-Step Setup

### 1. Create Firebase Project

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click **"Add project"** or **"Create a project"**
3. Enter project name: **Academic Ally** (or your preferred name)
4. Uncheck "Enable Google Analytics" (optional for now)
5. Click **"Create project"**
6. Wait for project to be created (1-2 minutes)

### 2. Register Your Android App

1. In Firebase Console, you'll see a welcome screen
2. Click the **Android icon** (or click "+ Add app")
3. Fill in the following:
   - **Android package name**: `com.example.myapplication`
   - **App nickname**: `Academic Ally` (optional)
   - **Debug SHA-1**: Leave empty for now (not needed for development)
4. Click **"Register app"**

### 3. Download google-services.json

1. After registration, you'll see a download prompt
2. Click **"Download google-services.json"**
3. **Important**: Save this file securely, don't commit to public repos
4. The file will look like this:
```json
{
  "type": "service_account",
  "project_id": "academic-ally-xxxxx",
  "private_key_id": "...",
  ...
}
```

### 4. Place google-services.json in Your Project

1. Locate the `app/` folder in your project (at the same level as `build.gradle.kts`)
2. Place the `google-services.json` file there
3. Your structure should look like:
```
MyApplication/
├── app/
│   ├── google-services.json     ← Place it here
│   ├── build.gradle.kts
│   ├── src/
│   └── ...
├── build.gradle.kts
└── ...
```

### 5. Enable Authentication

1. In Firebase Console, go to **Build** (left sidebar)
2. Click **"Authentication"**
3. Click **"Get started"** (if first time)
4. Go to **"Sign-in method"** tab
5. Enable these providers:
   - **Email/Password**: Click it, toggle "Enable", click "Save"
   - **Google**: Click it, toggle "Enable"
     - Enter support email
     - Click "Save"

6. You should now see:
   - ✅ Email/Password
   - ✅ Google

### 6. Enable Firestore Database

1. In Firebase Console, go to **Build** → **Firestore Database**
2. Click **"Create database"** (or **"Start collection"** if it exists)
3. Choose location (select closest to you, or default)
4. **IMPORTANT**: Select **"Start in test mode"** (for development)
   - This allows read/write without authentication rules
   - ⚠️ Not suitable for production
5. Click **"Enable"**
6. You should see an empty Firestore console

### 7. Create Firestore Collections (Optional - for testing)

You can manually create sample data:

1. In Firestore, click **"+ Start collection"**
2. Create collection: `users`
3. Add a document with:
   ```json
   {
     "name": "John Doe",
     "email": "john@example.com",
     "rollNumber": "22UCS001"
   }
   ```
4. Repeat for other collections if you want test data

### 8. Sync Gradle and Build

1. Open the project in Android Studio
2. Android Studio should automatically ask to sync Gradle
3. If not, go to **File** → **Sync Now**
4. Wait for sync to complete
5. You should see 0 errors

### 9. Run the App

1. Connect an Android device or start an emulator
2. Click the **Run** ▶ button in Android Studio
3. Select your device
4. Wait for build and installation
5. App should launch!

---

## Testing the Setup

### Test Authentication

1. On app launch, you should see login screen
2. Click **"Sign up"**
3. Enter test credentials:
   - Name: Test User
   - Email: test@example.com
   - Password: Test@123
4. Click signup
5. You should be redirected to homepage

### Test Firestore

1. After signup, create a note (in Notes screen)
2. Go to [Firebase Console](https://console.firebase.google.com/)
3. Select your project → Firestore Database
4. You should see a new `notes` collection with your note!

---

## Troubleshooting

### "google-services.json not found" Error

**Solution**:
- Make sure file is in `app/` folder (not `app/src/main/`)
- File name must be exactly `google-services.json` (lowercase, no spaces)
- Rebuild project after adding the file

### "Authentication not working"

**Solution**:
- Go to Firebase Console → Authentication
- Check if Email/Password is enabled
- Check if Google is enabled
- Try logging in with email/password first

### "Firestore operations failing"

**Solution**:
- Go to Firebase Console → Firestore Database
- Check if database is created and active
- Make sure you're in **Test mode** (for development)
- Check security rules (should be permissive in test mode)

### "Build fails with Firebase errors"

**Solution**:
- Clean project: **Build** → **Clean Project**
- Sync Gradle: **File** → **Sync Now**
- Rebuild: **Build** → **Rebuild Project**
- Check Android Studio logs for specific errors

### "App crashes on login"

**Solution**:
- Check Android Studio Logcat for error messages
- Verify Firebase project ID matches
- Make sure google-services.json has correct content
- Try restarting emulator/device

---

## Production Deployment

Before deploying to Play Store:

### 1. Update Firestore Security Rules

Replace test mode rules with:

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    // Users can only access their own data
    match /users/{userId} {
      allow read, write: if request.auth.uid == userId;
    }
    
    match /attendance/{doc=**} {
      allow read, write: if request.auth.uid == resource.data.userId;
    }
    
    match /timetables/{doc=**} {
      allow read: if request.auth.uid == resource.data.userId;
    }
    
    match /submissions/{doc=**} {
      allow read, write: if request.auth.uid == resource.data.userId;
    }
    
    match /notes/{doc=**} {
      allow read, write: if request.auth.uid == resource.data.userId;
    }
  }
}
```

### 2. Get Debug SHA-1 for Signing

```bash
# On Windows (PowerShell):
cd %USERPROFILE%\.android
keytool -list -v -keystore debug.keystore -alias androiddebugkey -storepass android -keypass android

# On Mac/Linux:
cd ~/.android
keytool -list -v -keystore debug.keystore -alias androiddebugkey -storepass android -keypass android
```

Add the SHA-1 to Firebase Console → Project Settings → Android app

### 3. Generate Release Key

```bash
# Generate keystore
keytool -genkey -v -keystore release.keystore -keyalg RSA -keysize 2048 -validity 10000 -alias release

# Get SHA-1 of release key
keytool -list -v -keystore release.keystore -alias release
```

---

## Resources

- [Firebase Documentation](https://firebase.google.com/docs)
- [Android Studio Guide](https://developer.android.com/studio/intro)
- [Firestore Security Rules](https://firebase.google.com/docs/firestore/security)
- [Firebase Authentication](https://firebase.google.com/docs/auth)

---

## Support

If you face issues:
1. Check all steps are complete
2. Review error logs in Android Studio Logcat
3. Check Firebase Console for any alerts
4. Try the troubleshooting section above

Happy coding! 🚀
