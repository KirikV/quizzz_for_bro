package com.example.quizzz_for_bro

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizzz_for_bro.databinding.ActivityMainBinding
import data.QuestionsRepository
import model.Question


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private var currentQuestionIndex = 0
    private lateinit var allQuestions: List<Question>

    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        val repo = QuestionsRepository()
        allQuestions = repo.getQuestion()


        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.button1.setOnClickListener { handleAnswer(binding.button1.text.toString()) }
        binding.button2.setOnClickListener { handleAnswer(binding.button1.text.toString()) }
        binding.button3.setOnClickListener { handleAnswer(binding.button1.text.toString()) }
        binding.button4.setOnClickListener { handleAnswer(binding.button1.text.toString()) }

        updateUI()
    }

    private fun handleAnswer(selectedAnswer: String) {
        val currentQuestion = allQuestions[currentQuestionIndex]
        if (selectedAnswer == currentQuestion.answers[currentQuestion.correctIdAnswer]) {
            score++
            Toast.makeText(this, "Верно!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Ошибка!", Toast.LENGTH_SHORT).show()
        }
        if (currentQuestionIndex < allQuestions.size - 1) {
            currentQuestionIndex++
            updateUI()
        } else {
            showFinishDialog()
        }

    }


    private fun updateUI() {
        val q = allQuestions[currentQuestionIndex]
        binding.questionView.text = q.text
        binding.button1.text = allQuestions[currentQuestionIndex].answers[0]
        binding.button2.text = allQuestions[currentQuestionIndex].answers[1]
        binding.button3.text = allQuestions[currentQuestionIndex].answers[2]
        binding.button4.text = allQuestions[currentQuestionIndex].answers[3]
    }

    private fun showFinishDialog(){
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Финиш!!! Ваш счёт - $score")

        builder.setPositiveButton("Вернуться на старт") { _, _ ->
            currentQuestionIndex = 0
            score = 0
            updateUI()
        }
        builder.setNegativeButton("Выход") { _, _ ->
            finish()
        }

        builder.show()
    }

}

