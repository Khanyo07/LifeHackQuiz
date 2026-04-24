package com.example.lifehackquiz   // use your actual package name

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    // Our list of questions
    private lateinit var questions: List<Question>
    // Which question are we on
    private var currentIndex = 0
    // How many correct answers so far
    private var score = 0
    // Stores the user's answers (true = they said Hack, false = Myth, null = not answered)
    private val userAnswers = mutableListOf<Boolean?>()

    // Views from the layout
    private lateinit var tvQuestion: TextView
    private lateinit var btnTrue: Button
    private lateinit var btnFalse: Button
    private lateinit var tvFeedback: TextView
    private lateinit var btnNext: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        // Connect the views
        tvQuestion = findViewById(R.id.tvQuestion)
        btnTrue = findViewById(R.id.btnTrue)
        btnFalse = findViewById(R.id.btnFalse)
        tvFeedback = findViewById(R.id.tvFeedback)
        btnNext = findViewById(R.id.btnNext)

        // Load the questions from our QuestionBank
        questions = QuestionBank.getQuestions()
        // Pre-fill the answers list with nulls
        for (i in questions.indices) {
            userAnswers.add(null)
        }

        // Show the first question
        showQuestion()

        // Button listeners
        btnTrue.setOnClickListener { handleAnswer(true) }
        btnFalse.setOnClickListener { handleAnswer(false) }
        btnNext.setOnClickListener { moveToNext() }
    }

    /**
     * Displays the current question and resets the answer buttons.
     */
    private fun showQuestion() {
        val q = questions[currentIndex]
        tvQuestion.text = q.statement

        // Clear feedback, enable answer buttons, disable Next
        tvFeedback.text = ""
        btnTrue.isEnabled = true
        btnFalse.isEnabled = true
        btnNext.isEnabled = false
    }

    /**
     * Called when the user picks True or False.
     * @param userChoseHack – what the user pressed (true = Hack, false = Myth)
     */
    private fun handleAnswer(userChoseHack: Boolean) {
        val q = questions[currentIndex]
        val isCorrect = (q.isHack == userChoseHack)

        // Save what the user picked
        userAnswers[currentIndex] = userChoseHack

        // Update score and feedback
        if (isCorrect) {
            score++
            tvFeedback.text = "Correct! That's a real time-saver!"
            Log.d("QuizActivity", "Question ${q.id}: Correct, score = $score")
        } else {
            tvFeedback.text = "Wrong! That's just an urban myth."
            Log.d("QuizActivity", "Question ${q.id}: Wrong")
        }

        // Lock the answer buttons so they can't be pressed again before Next
        btnTrue.isEnabled = false
        btnFalse.isEnabled = false
        btnNext.isEnabled = true
    }

    /**
     * Moves to the next question or goes to the Score screen if all questions are done.
     */
    private fun moveToNext() {
        if (currentIndex < questions.size - 1) {
            // There are more questions – go to the next one
            currentIndex++
            showQuestion()
        } else {
            // All questions answered – open ScoreActivity
            val intent = Intent(this, ScoreActivity::class.java).apply {
                putExtra("score", score)
                putExtra("total", questions.size)
                putExtra("questions", ArrayList(questions))           // Question is Serializable
                putExtra("userAnswers", userAnswers.toTypedArray())   // Array of Boolean?
            }
            startActivity(intent)
            finish()   // close QuizActivity so the user can't come back
        }
    }
}