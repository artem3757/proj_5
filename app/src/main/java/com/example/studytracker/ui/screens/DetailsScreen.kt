package com.example.studytracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.example.studytracker.model.studyActions
import com.example.studytracker.ui.viewModel.StudyViewModel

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


    val savedNote = state.notes[id].orEmpty()


    var noteText by rememberSaveable(id) {
        mutableStateOf(savedNote)
    }


    LaunchedEffect(savedNote) {
        noteText = savedNote
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("Назад")
        }

        Spacer(Modifier.height(24.dp))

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

        Text(
            text = "Мои заметки",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = noteText,
            onValueChange = { noteText = it },
            label = {
                Text("Запиши важные мысли")
            },
            modifier = Modifier.fillMaxWidth(),
            minLines = 4,
            maxLines = 8
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.saveNote(id, noteText)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Сохранить заметку")
        }
    }
}