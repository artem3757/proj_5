package com.example.studytracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.example.studytracker.model.studyActions
import com.example.studytracker.ui.viewModel.StudyViewModel
import androidx.compose.ui.platform.LocalContext
import com.example.studytracker.util.ShareUtils

@Composable
fun HomeScreen(
    viewModel: StudyViewModel,
    onDetailsClick: (Int) -> Unit,
    onSettingsClick: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    var showDialog by remember { mutableStateOf(false) }
    var customHours by remember { mutableStateOf("1") }

    val percentage =
        (state.progress / state.dailyGoal).coerceIn(0f, 1f)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Study Tracker",
                    style = MaterialTheme.typography.headlineMedium
                )

                Text(
                    text = "Привет, ${state.userName}!"
                )
            }

            TextButton(onClick = onSettingsClick) {
                Text("Настройки")
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Твой прогресс",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "${state.progress} / ${state.dailyGoal} ч",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(8.dp))

        LinearProgressIndicator(
            progress = { percentage },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "${(percentage * 100).toInt()}% цели выполнено"
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                val shareText = """
            Мой прогресс в StudyTrack

            Имя: ${state.userName}
            Подготовка: ${state.progress} часов
            Дневная цель: ${state.dailyGoal} часов
        """.trimIndent()

                ShareUtils.shareProgress(
                    context = context,
                    userName = state.userName,
                    progress = state.progress,
                    goal = state.dailyGoal
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Поделиться прогрессом")
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Добавить время",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { viewModel.addHours(1f) },
                modifier = Modifier.weight(1f)
            ) {
                Text("+1 ч")
            }

            Button(
                onClick = { viewModel.addHours(2f) },
                modifier = Modifier.weight(1f)
            ) {
                Text("+2 ч")
            }

            OutlinedButton(
                onClick = { showDialog = true },
                modifier = Modifier.weight(1f)
            ) {
                Text("+ своё")
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Учебные направления",
            style = MaterialTheme.typography.titleMedium
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = studyActions,
                key = { it.id }
            ) { action ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        onDetailsClick(action.id)
                    }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = action.title,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = state.descriptions[action.id] ?: action.description,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }

                    }
                }
            }
        }

        OutlinedButton(
            onClick = { viewModel.resetProgress() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Сбросить прогресс")
        }
    }

    if (showDialog) {

        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },

            title = {
                Text("Добавить часы")
            },

            text = {
                OutlinedTextField(
                    value = customHours,
                    onValueChange = {
                        customHours = it
                    },
                    label = {
                        Text("Количество часов")
                    }
                )
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        val hours = customHours
                            .replace(',', '.')
                            .toFloatOrNull()

                        if (hours != null && hours > 0f) {
                            viewModel.addHours(hours)
                            showDialog = false
                        }
                    }
                ) {
                    Text("Добавить")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                    }
                ) {
                    Text("Отмена")
                }
            }
        )
    }
}