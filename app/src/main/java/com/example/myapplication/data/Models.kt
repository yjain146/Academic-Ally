package com.example.myapplication.data

import com.google.firebase.firestore.DocumentId
import java.io.Serializable

data class User(
    @DocumentId
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val rollNumber: String = "",
    val createdAt: Long = System.currentTimeMillis()
) : Serializable

data class Attendance(
    @DocumentId
    val id: String = "",
    val userId: String = "",
    val courseCode: String = "",
    val courseName: String = "",
    val date: String = "",
    val status: String = "", // "Present" or "Absent"
    val percentage: Double = 0.0,
    val timestamp: Long = System.currentTimeMillis()
) : Serializable

data class Timetable(
    @DocumentId
    val id: String = "",
    val userId: String = "",
    val courseCode: String = "",
    val courseName: String = "",
    val day: String = "", // "Monday", "Tuesday", etc.
    val startTime: String = "", // "09:00"
    val endTime: String = "", // "10:30"
    val classroom: String = "",
    val professor: String = "",
    val timestamp: Long = System.currentTimeMillis()
) : Serializable

data class Submission(
    @DocumentId
    val id: String = "",
    val userId: String = "",
    val courseCode: String = "",
    val courseName: String = "",
    val title: String = "",
    val description: String = "",
    val dueDate: String = "",
    val status: String = "", // "Pending", "Submitted", "Graded"
    val grade: String = "",
    val feedBack: String = "",
    val timestamp: Long = System.currentTimeMillis()
) : Serializable

data class Note(
    @DocumentId
    val id: String = "",
    val userId: String = "",
    val title: String = "",
    val content: String = "",
    val category: String = "", // "General", "Course", etc.
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) : Serializable
