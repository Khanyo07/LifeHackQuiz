package com.example.lifehackquiz

object QuestionBank {
    fun getQuestions(): List<Question> = listOf(
        Question(1, "Placing a wet phone in rice dries it out safely.", false,
            "Rice can leave dust and starch; silica gel is better."),

        Question(2, "Adding salt makes pasta water boil faster.", false,
            "Salt raises boiling point slightly but doesn't speed up cooking."),

        Question(3, "Ctrl+Shift+T reopens a closed browser tab.", true,
            "Yes! Works in most browsers."),
        // Add 7-10 more creative hacks/myths
    )
}