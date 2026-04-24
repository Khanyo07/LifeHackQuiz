package com.example.lifehackquiz

import android.graphics.Color
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReviewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_review)

        val questions = intent.getSerializableExtra("questions") as ArrayList<Question>
        val userAnswers = intent.getSerializableExtra("userAnswers") as Array<Boolean?>

        val container = findViewById<LinearLayout>(R.id.containerReview)

        for (i in questions.indices) {
            val q = questions[i]
            val userAnswer = userAnswers[i]
            val isCorrect = (userAnswer != null) && (userAnswer == q.isHack)

            // Create a card for this question
            val card = TextView(this)
            card.text = buildString {
                appendLine("${q.id}. ${q.statement}")
                appendLine("Your answer: ${if (userAnswer == true) "Hack" else "Myth"}")
                appendLine("Correct: ${if (q.isHack) "Hack" else "Myth"}")
                appendLine(if (isCorrect) "✅ Correct" else "❌ Incorrect")
                appendLine("Explanation: ${q.explanation}")
            }
            // Some styling to make it look like a card
            card.setPadding(24, 16, 24, 16)
            card.setBackgroundColor(
                if (isCorrect) 0xFFD4EDDA.toInt()  // light green
                else 0xFFF8D7DA.toInt()            // light red
            )
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.bottomMargin = 16
            card.layoutParams = params
            container.addView(card)
        }
    }
}