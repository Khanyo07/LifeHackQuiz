package com.example.lifehackquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ScoreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        // Get data from the Intent
        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 0)

        // Display score
        val tvScore = findViewById<TextView>(R.id.tvScoreSummary)
        tvScore.text = "You got $score out of $total correct!"

        // Personalised feedback
        val tvFeedback = findViewById<TextView>(R.id.tvFeedback)
        val percentage = score.toDouble() / total
        tvFeedback.text = when {
            percentage >= 0.8 -> "Master Hacker! Great job!"
            percentage >= 0.5 -> "Not bad, keep practising!"
            else -> "Stay safe online! Try again."
        }

        // Review button – send the whole question list and userAnswers to ReviewActivity
        findViewById<Button>(R.id.btnReview).setOnClickListener {
            val questions = intent.getSerializableExtra("questions") as ArrayList<Question>
            val userAnswers = intent.getSerializableExtra("userAnswers") as Array<Boolean?>

            val intent = Intent(this, ReviewActivity::class.java).apply {
                putExtra("questions", questions)
                putExtra("userAnswers", userAnswers)
            }
            startActivity(intent)
        }
    }
}