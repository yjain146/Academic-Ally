package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.Attendance
import com.example.myapplication.data.Note
import com.example.myapplication.data.Submission
import com.example.myapplication.data.Timetable
import com.example.myapplication.repository.DataRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DataViewModel : ViewModel() {
    private val dataRepository = DataRepository()

    private val _attendanceList = MutableStateFlow<List<Attendance>>(emptyList())
    val attendanceList: StateFlow<List<Attendance>> = _attendanceList

    private val _timetableList = MutableStateFlow<List<Timetable>>(emptyList())
    val timetableList: StateFlow<List<Timetable>> = _timetableList

    private val _submissionList = MutableStateFlow<List<Submission>>(emptyList())
    val submissionList: StateFlow<List<Submission>> = _submissionList

    private val _notesList = MutableStateFlow<List<Note>>(emptyList())
    val notesList: StateFlow<List<Note>> = _notesList

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun fetchAttendance(userId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = dataRepository.getAttendance(userId)
            result.onSuccess { attendance ->
                _attendanceList.value = attendance
                _errorMessage.value = null
            }
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
            _isLoading.value = false
        }
    }

    fun fetchTimetable(userId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = dataRepository.getTimetable(userId)
            result.onSuccess { timetables ->
                _timetableList.value = timetables
                _errorMessage.value = null
            }
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
            _isLoading.value = false
        }
    }

    fun fetchSubmissions(userId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = dataRepository.getSubmissions(userId)
            result.onSuccess { submissions ->
                _submissionList.value = submissions
                _errorMessage.value = null
            }
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
            _isLoading.value = false
        }
    }

    fun fetchNotes(userId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = dataRepository.getNotes(userId)
            result.onSuccess { notes ->
                _notesList.value = notes
                _errorMessage.value = null
            }
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
            _isLoading.value = false
        }
    }

    fun addAttendance(attendance: Attendance) {
        viewModelScope.launch {
            val result = dataRepository.addAttendance(attendance)
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
        }
    }

    fun addTimetable(timetable: Timetable) {
        viewModelScope.launch {
            val result = dataRepository.addTimetable(timetable)
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
        }
    }

    fun addSubmission(submission: Submission) {
        viewModelScope.launch {
            val result = dataRepository.addSubmission(submission)
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
        }
    }

    fun addNote(note: Note) {
        viewModelScope.launch {
            val result = dataRepository.addNote(note)
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
        }
    }

    fun updateNote(noteId: String, note: Note) {
        viewModelScope.launch {
            val result = dataRepository.updateNote(noteId, note)
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
        }
    }

    fun deleteNote(noteId: String) {
        viewModelScope.launch {
            val result = dataRepository.deleteNote(noteId)
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}
