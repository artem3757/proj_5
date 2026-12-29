package com.example.studytracker.ui.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.example.studytracker.ui.viewModel.StudyViewModel

@Composable
fun SettingsScreen(
    viewModel: StudyViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    var name by remember(state.userName) {
        mutableStateOf(state.userName)
    }

    var goal by remember(state.dailyGoal) {
        mutableStateOf(state.dailyGoal.toString())
    }

    var darkTheme by remember(state.isDarkTheme) {
        mutableStateOf(state.isDarkTheme)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        TextButton(onClick = onBack) {
            Text("← Назад")
        }

        Text(
            text = "Настройки",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(24.dp))

        Text("Имя пользователя")

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(20.dp))

        Text("Дневная цель (часы)")

        OutlinedTextField(
            value = goal,
            onValueChange = { goal = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Тёмная тема")

            Switch(
                checked = darkTheme,
                onCheckedChange = {
                    darkTheme = it
                }
            )
        }

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = {
                val newGoal = goal.toIntOrNull()

                if (name.isNotBlank() &&
                    newGoal != null &&
                    newGoal > 0
                ) {
                    viewModel.saveSettings(
                        name = name.trim(),
                        goal = newGoal,
                        darkTheme = darkTheme
                    )

                    onBack()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Сохранить")
        }
    }
}