package com.example.studytracker.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studytracker.ui.theme.StudyTrackTheme
import com.example.studytracker.ui.viewModel.StudyViewModel
import com.example.studytracker.ui.navigation.AppNavHost

@Composable
fun StudyTrackApp() {
    val viewModel: StudyViewModel = viewModel()

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    StudyTrackTheme(
        darkTheme = uiState.isDarkTheme
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = androidx.compose.material3.MaterialTheme.colorScheme.background
        ) {
            AppNavHost(viewModel = viewModel)
        }
    }
}