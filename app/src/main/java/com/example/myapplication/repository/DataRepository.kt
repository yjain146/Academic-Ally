package com.example.myapplication.repository

import com.example.myapplication.data.Attendance
import com.example.myapplication.data.Note
import com.example.myapplication.data.Submission
import com.example.myapplication.data.Timetable
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class DataRepository {
    private val firestore = FirebaseFirestore.getInstance()

    // Attendance Operations
    suspend fun getAttendance(userId: String): Result<List<Attendance>> {
        return try {
            val documents = firestore.collection("attendance")
                .whereEqualTo("userId", userId)
                .orderBy("date", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get()
                .await()
            val attendance = documents.toObjects(Attendance::class.java)
            Result.success(attendance)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addAttendance(attendance: Attendance): Result<String> {
        return try {
            val docRef = firestore.collection("attendance").add(attendance).await()
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Timetable Operations
    suspend fun getTimetable(userId: String): Result<List<Timetable>> {
        return try {
            val documents = firestore.collection("timetables")
                .whereEqualTo("userId", userId)
                .orderBy("day")
                .get()
                .await()
            val timetables = documents.toObjects(Timetable::class.java)
            Result.success(timetables)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addTimetable(timetable: Timetable): Result<String> {
        return try {
            val docRef = firestore.collection("timetables").add(timetable).await()
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Submission Operations
    suspend fun getSubmissions(userId: String): Result<List<Submission>> {
        return try {
            val documents = firestore.collection("submissions")
                .whereEqualTo("userId", userId)
                .orderBy("dueDate", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get()
                .await()
            val submissions = documents.toObjects(Submission::class.java)
            Result.success(submissions)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addSubmission(submission: Submission): Result<String> {
        return try {
            val docRef = firestore.collection("submissions").add(submission).await()
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateSubmission(submissionId: String, submission: Submission): Result<Unit> {
        return try {
            firestore.collection("submissions").document(submissionId).set(submission).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Notes Operations
    suspend fun getNotes(userId: String): Result<List<Note>> {
        return try {
            val documents = firestore.collection("notes")
                .whereEqualTo("userId", userId)
                .orderBy("updatedAt", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get()
                .await()
            val notes = documents.toObjects(Note::class.java)
            Result.success(notes)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addNote(note: Note): Result<String> {
        return try {
            val docRef = firestore.collection("notes").add(note).await()
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateNote(noteId: String, note: Note): Result<Unit> {
        return try {
            firestore.collection("notes").document(noteId).set(note).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteNote(noteId: String): Result<Unit> {
        return try {
            firestore.collection("notes").document(noteId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
