package com.example.studytracker.model

data class AppUiState(
    val userName: String = "Студент",
    val dailyGoal: Int = 6,
    val progress: Float = 0f,
    val isDarkTheme: Boolean = true,
    val notes: Map<Int, String> = emptyMap(),
    val descriptions: Map<Int, String> = emptyMap()
)