package com.kathey.example.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.kathey.example.model.QuizQuestion

object QuizJsonHelper {

    fun loadQuizzes(
        context: Context
    ): List<QuizQuestion> {

        val json = context.assets
            .open("quizzes.json")
            .bufferedReader()
            .use { it.readText() }

        val type =
            object : TypeToken<List<QuizQuestion>>() {}.type

        return Gson().fromJson(json, type)
    }
}