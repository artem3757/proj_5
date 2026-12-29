package com.example.studytracker.model

import kotlinx.serialization.Serializable

@Serializable
data class StudyAction(
    val id: Int,
    val title: String,
    val description: String
)


val studyActions = listOf(
    StudyAction(
        id = 1,
        title = "Линейная алгебра",
        description = "Решение пробных вариантов"
    ),
    StudyAction(
        id = 2,
        title = "Математический анализ",
        description = "Разбор пределов, решение пробных вариантов"
    ),
    StudyAction(
        id = 3,
        title = "Физика",
        description = "Повторение всех тем"
    ),
    StudyAction(
        id = 4,
        title = "Нач. Геометрия",
        description = "Разобраться со вторым заданием, посмотреть про экзамен"
    )
)