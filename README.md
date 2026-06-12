# Academic Ally - Attendance & Submission Management App

A Kotlin-based Android application for college students to manage attendance, view timetables, track submissions, and maintain notes. Built with **Jetpack Compose** and **Firebase** for real-time data synchronization.

## Features

✅ **User Authentication**
- Email/Password registration and login
- Google Sign-in integration
- Secure user profile management

✅ **Attendance Tracking**
- Real-time attendance records
- Attendance percentage calculation
- Course-wise attendance statistics

✅ **Timetable Management**
- View class schedule by day
- Course details and classroom information
- Professor contact information

✅ **Assignment/Submission Tracking**
- Track pending submissions
- View due dates and assignment details
- Track submission status and grades
- Receive feedback from instructors

✅ **Notes Management**
- Create and organize notes
- Categorize notes by subject
- Edit and delete notes
- Quick access to important information

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Modern Android UI)
- **Backend**: Firebase (Authentication + Firestore)
- **Authentication**: Firebase Auth + Google Sign-in
- **Database**: Firestore Real-time Database
- **Architecture**: MVVM (Model-View-ViewModel)

## Project Structure

```
MyApplication/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/myapplication/
│   │   │   ├── data/
│   │   │   │   └── Models.kt          # Data classes (User, Attendance, etc.)
│   │   │   ├── repository/
│   │   │   │   ├── AuthRepository.kt  # Authentication logic
│   │   │   │   └── DataRepository.kt  # Firestore operations
│   │   │   ├── viewmodel/
│   │   │   │   ├── AuthViewModel.kt   # Auth UI state management
│   │   │   │   └── DataViewModel.kt   # Data UI state management
│   │   │   ├── MainActivity.kt        # Main entry point
│   │   │   ├── Homepage.kt            # Dashboard screen
│   │   │   ├── Notes.kt               # Notes management
│   │   │   ├── Submission.kt          # Submissions view
│   │   │   └── [other screens]
│   │   └── res/                       # UI resources (images, strings)
│   ├── build.gradle.kts               # App dependencies
│   └── AndroidManifest.xml
├── build.gradle.kts                   # Root build configuration
├── settings.gradle.kts                # Project settings
└── google-services.json               # Firebase config (ADD THIS)
```

## Prerequisites

Before running this project, you need:

1. **Android Studio** (Giraffe or later)
2. **Firebase Project** - [Create one here](https://console.firebase.google.com/)
3. **Kotlin** (included with Android Studio)
4. **Android SDK 28** or higher

## Setup Instructions

### Step 1: Clone/Download the Project
```bash
git clone <repository-url>
cd MyApplication
```

### Step 2: Create a Firebase Project

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click "Create a new project" or select existing project
3. Name it (e.g., "Academic Ally")
4. Enable Google Analytics (optional)
5. Click "Create project"

### Step 3: Enable Firebase Services

1. In Firebase Console, go to **Build** section
2. Enable **Authentication**:
   - Click "Authentication"
   - Go to "Sign-in method"
   - Enable: **Email/Password**, **Google**
3. Enable **Firestore Database**:
   - Click "Firestore Database"
   - Click "Create database"
   - Start in **Test mode** (for development)
   - Choose a location
   - Click "Enable"

### Step 4: Register Your Android App

1. In Firebase Console, click **Project Settings** (⚙️ icon)
2. Under "Your apps", click **Add app** → **Android**
3. Fill in details:
   - Package name: `com.example.myapplication`
   - App nickname: `Academic Ally` (optional)
   - Debug SHA-1: (optional for now)
4. Click "Register app"
5. Download `google-services.json`
6. Place it in: `app/google-services.json`

### Step 5: Open in Android Studio

1. Open Android Studio
2. Select **File** → **Open** → Select the `MyApplication` folder
3. Android Studio will sync Gradle automatically

### Step 6: Run the App

1. Connect an Android device or start an emulator
2. Click **Run** ▶ in Android Studio
3. Select your device
4. App will build and launch

## Firestore Database Structure

The app uses these Firestore collections:

### `users` Collection
```json
{
  "id": "user_uuid",
  "name": "John Doe",
  "email": "john@example.com",
  "rollNumber": "22UCS001",
  "createdAt": 1682500000000
}
```

### `attendance` Collection
```json
{
  "id": "doc_id",
  "userId": "user_uuid",
  "courseCode": "CSE101",
  "courseName": "Data Structures",
  "date": "2024-06-10",
  "status": "Present",
  "percentage": 85.5,
  "timestamp": 1682500000000
}
```

### `timetables` Collection
```json
{
  "id": "doc_id",
  "userId": "user_uuid",
  "courseCode": "CSE101",
  "courseName": "Data Structures",
  "day": "Monday",
  "startTime": "09:00",
  "endTime": "10:30",
  "classroom": "CS-301",
  "professor": "Dr. Smith",
  "timestamp": 1682500000000
}
```

### `submissions` Collection
```json
{
  "id": "doc_id",
  "userId": "user_uuid",
  "courseCode": "CSE101",
  "courseName": "Data Structures",
  "title": "Assignment 1",
  "description": "Implement Stack Data Structure",
  "dueDate": "2024-06-20",
  "status": "Pending",
  "grade": "",
  "feedBack": "",
  "timestamp": 1682500000000
}
```

### `notes` Collection
```json
{
  "id": "doc_id",
  "userId": "user_uuid",
  "title": "Important Concepts",
  "content": "Notes content here",
  "category": "DSA",
  "createdAt": 1682500000000,
  "updatedAt": 1682500000000
}
```

## Testing with Sample Data

After login, you can manually add sample data:

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Select your project
3. Go to **Firestore Database**
4. Create documents in each collection
5. Refresh the app to see the data

## Features Implemented

### Authentication Screen
- Email/Password registration
- Email/Password login
- Google Sign-in button
- Form validation
- Error handling

### Homepage
- User profile display
- Quick access to main features
- Dashboard overview

### Attendance Screen
- Display all attendance records
- Show attendance percentage
- Course-wise view

### Timetable Screen
- View schedule by day
- Show class timings
- Classroom and professor info

### Submissions Screen
- List all assignments
- Show due dates
- Display submission status
- Show grades and feedback

### Notes Screen
- View all notes
- Add new notes
- Edit existing notes
- Delete notes
- Categorize notes

## Building for Release

To build a release version:

```bash
# Generate signed APK
./gradlew assembleRelease

# Or use Android Studio:
# Build → Generate Signed Bundle/APK
```

## Dependencies

Key dependencies added:
- `Firebase Authentication`: For user login/signup
- `Cloud Firestore`: For real-time database
- `Firebase BOM`: For version management
- `Google Play Services Auth`: For Google Sign-in
- `Jetpack Compose`: For modern UI
- `Kotlin Coroutines`: For async operations

## Troubleshooting

### Build Errors
- Ensure `google-services.json` is in the `app/` folder
- Run `Build` → `Clean Project` and rebuild
- Check Gradle sync

### Firebase Connection Issues
- Verify internet permission in `AndroidManifest.xml`
- Check Firebase project is properly configured
- Ensure Firestore is in test mode (for development)
- Check authentication methods are enabled

### App Crashes
- Check Logcat for error messages
- Verify Firestore security rules (use test mode for dev)
- Ensure user data structure matches models

## Security Notes

⚠️ **Development Mode**
- Firestore is in test mode (public read/write)
- Not suitable for production
- Add security rules before deploying

**Production Security Rules:**
```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /users/{document=**} {
      allow read, write: if request.auth.uid == resource.data.userId;
    }
    match /attendance/{document=**} {
      allow read, write: if request.auth.uid == resource.data.userId;
    }
    match /timetables/{document=**} {
      allow read: if request.auth.uid == resource.data.userId;
    }
    match /submissions/{document=**} {
      allow read, write: if request.auth.uid == resource.data.userId;
    }
    match /notes/{document=**} {
      allow read, write: if request.auth.uid == resource.data.userId;
    }
  }
}
```

## Future Enhancements

- Push notifications for deadlines
- Offline data sync
- Dark mode support
- Analytics dashboard
- Parent/Guardian notifications
- Integration with college ERP systems
- Peer study groups

## License

This project is open source and available under the MIT License.

## Support

For issues or questions:
1. Check the troubleshooting section
2. Review Logcat output
3. Check Firebase Console for errors
4. Create an issue in the repository

---

**Built with ❤️ using Kotlin and Firebase**

Happy coding! 🚀
