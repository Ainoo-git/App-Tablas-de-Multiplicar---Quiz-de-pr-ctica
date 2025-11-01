package com.curso20252026.apptablasmultiplicar

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tablas.Pregunta
import kotlin.random.Random

class QuizActivity : AppCompatActivity() {

    private lateinit var rvPreguntas: RecyclerView
    private lateinit var btnCorregir: Button
    private lateinit var tvResultado: TextView

    private var numQuizs = 30

    private var preguntas = mutableListOf<Pregunta>()
    private lateinit var adapter: QuizAdapter

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        rvPreguntas = findViewById(R.id.tvPreguntas)
        btnCorregir = findViewById(R.id.btnCorregir)
        tvResultado = findViewById(R.id.tvResultado)

        generarPreguntas()


        adapter = QuizAdapter(preguntas)
        rvPreguntas.layoutManager = LinearLayoutManager(this)
        rvPreguntas.adapter = adapter

        btnCorregir.setOnClickListener {

            corregirQuiz()
            val aciertos = adapter.calcularAciertos()
            val total = preguntas.size
            tvResultado.text = "Resultado: $aciertos/$total aciertos"


            val mensaje = when {
                aciertos == total -> "¡Perfecto! "
                aciertos >= total * 0.7 -> "¡Muy bien! "
                else -> "Sigue practicando "
            }
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
        }
    }

    private fun generarPreguntas() {
        preguntas.clear()
        repeat(numQuizs) {
            val a = Random.nextInt(1, 10)
            val b = Random.nextInt(1, 10)
            preguntas.add(Pregunta(a, b))
        }
    }

    private fun corregirQuiz() {
        preguntas.forEach { pregunta ->
            pregunta.esCorrecta = pregunta.esCorrecta()
        }
        adapter.notifyDataSetChanged()
    }
}