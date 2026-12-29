package com.example.studytracker.util

import android.content.Context
import android.content.Intent

object ShareUtils {

    fun shareProgress(
        context: Context,
        userName: String,
        progress: Float,
        goal: Int
    ) {
        val text = """
            Делюсь прогрессом в Study Tracker!

            Пользователь: $userName
            Сегодня я занимался: $progress ч.
            Моя дневная цель: $goal ч.

            Продолжаю готовиться!
        """.trimIndent()

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }

        context.startActivity(
            Intent.createChooser(intent, "Поделиться прогрессом")
        )
    }
}