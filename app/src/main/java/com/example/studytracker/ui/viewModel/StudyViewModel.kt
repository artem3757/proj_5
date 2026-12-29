package com.example.studytracker.ui.viewModel


import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

import com.example.studytracker.data.StudyRepository
import com.example.studytracker.model.AppUiState

class StudyViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = StudyRepository(application)

    val uiState = repository.data.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AppUiState()
    )

    fun addHours(hours: Float) {
        if (hours <= 0f) return

        viewModelScope.launch {
            repository.addHours(hours)
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetProgress()
        }
    }

    fun saveSettings(
        name: String,
        goal: Int,
        darkTheme: Boolean
    ) {
        viewModelScope.launch {
            repository.saveSettings(
                name = name,
                goal = goal,
                darkTheme = darkTheme
            )
        }
    }

    fun saveNote(actionId: Int, note: String) {
        viewModelScope.launch {
            repository.saveNote(actionId, note)
        }
    }

    fun saveDescription(actionId: Int, description: String) {
        viewModelScope.launch {
            repository.saveDescription(actionId, description)
        }
    }
}