package com.example.studytracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.example.studytracker.model.studyActions
import com.example.studytracker.ui.viewModel.StudyViewModel
import com.example.studytracker.util.ShareUtils

@Composable
fun DetailsScreen(
    id: Int,
    viewModel: StudyViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val action = studyActions.find {
        it.id == id
    } ?: return

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        TextButton(onClick = onBack) {
            Text("Назад")
        }

        Spacer(Modifier.height(24.dp))

        if (action != null) {

            Text(
                text = action.title,
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = action.description,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(Modifier.height(32.dp))

            Button(
                onClick = {
                    ShareUtils.shareProgress(
                        context = context,
                        userName = state.userName,
                        progress = state.progress,
                        goal = state.dailyGoal
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Поделиться")
            }

        } else {

            Text("Направление не найдено")
        }
    }
}