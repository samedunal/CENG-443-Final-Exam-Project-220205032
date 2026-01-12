CENG443 FINAL PROJECT
Conference Registration & Verification System

Student Number: 220205032
Student Name : Fevzi Samed ÜNAL
Course: CENG443
Semester: Final Project

1. PROJECT OBJECTIVE 

This project is a Single Android Application developed to manage conference
participants. The application has two main functional screens:
1) Participant Registration
2) Participant Verification

The app allows new users to register with profile photos and verifies
attendees using a local database. The project strictly follows Android
Jetpack components, Room (SQLite) database, and MVVM architecture.

2. TECHNICAL SPECIFICATIONS

- Programming Language: Kotlin
- Architecture: MVVM (Model - View - ViewModel)
- Database: Room Persistence Library (SQLite)
- Hardware Integration: Camera using Android Intent


3. ARCHITECTURE (MVVM)

The application follows the MVVM pattern:

Activity (UI Layer)
        ↓
ViewModel
        ↓
Repository
        ↓
Room Database (DAO + Entity)

- Activities handle only UI logic.
- ViewModel manages data operations and UI state.
- Repository provides a clean data access layer.
- Room handles all database operations.

4. DATABASE DESIGN

Room Database Components:

Entity: ParticipantEntity
- userId (Int) -> Primary Key (Unique)
- fullName (String)
- title (String) [Prof, Dr, Student]
- type (Int)
    1 = Full
    2 = Student
    3 = None
- photoPath (String) -> Local file path of the photo

DAO: ParticipantDao
- Insert participant
- Query participant by user ID
- Retrieve participant data from local database

5. MODULE A: PARTICIPANT REGISTRATION

This screen allows users to register for the conference.

Features:
- User ID input (Unique Integer)
- Full Name input
- Title selection using Spinner (Prof, Dr, Student)
- Registration Type using RadioGroup:
    - Full
    - Student
    - None
- Camera integration using ImageView placeholder
- Conference Info button

Conference Info:
- Opens a conference website using Browser Intent
- Example URL used: https://ankarabilim.edu.tr/

Save Action:
- All user data and photo path are saved into the local Room database.
- Duplicate User IDs are not allowed.

6. MODULE B: PARTICIPANT VERIFICATION

This screen simulates the verification desk.

Features:
- User ID input field
- Verify button
- Local database query using Room

Verification Logic:
- If user is NOT found:
    - Error message is shown
    - Background color turns RED

- If user IS found:
    - User photo is displayed
    - User name is displayed
    - User title is displayed
    - Background color changes based on registration type:
        Type 1 (Full)    -> GREEN
        Type 2 (Student) -> BLUE
        Type 3 (None)    -> ORANGE


7. UI & ERROR HANDLING

- User-friendly XML-based layouts are used.
- The application does not crash if:
    - User ID is not found
    - Camera permission is denied or camera action is cancelled
- Smooth navigation between registration and verification screens.

8. NOTES

- Profile photos are stored as local files and referenced by file path.
- Activities do not directly access the database.
- All database operations are handled through MVVM layers.


