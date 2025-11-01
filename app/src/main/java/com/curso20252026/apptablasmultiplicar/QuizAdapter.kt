package com.curso20252026.apptablasmultiplicar

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.tablas.Pregunta

class QuizAdapter(private val preguntas: List<Pregunta>) :
    RecyclerView.Adapter<QuizAdapter.PreguntaViewHolder>() {

    inner class PreguntaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvEnunciado: TextView = view.findViewById(R.id.tvEnunciado)
        val etRespuesta: EditText = view.findViewById(R.id.etRespuesta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PreguntaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pregunta, parent, false)
        return PreguntaViewHolder(view)
    }

    override fun getItemCount(): Int = preguntas.size

    override fun onBindViewHolder(holder: PreguntaViewHolder, position: Int) {
        val pregunta = preguntas[position]

        holder.tvEnunciado.text = "${pregunta.a} x ${pregunta.b} ="
        holder.etRespuesta.setText(pregunta.respuestaUsuario?.toString() ?: "")

        pregunta.esCorrecta?.let { esCorrecta ->
            val colorRes = if (esCorrecta) R.color.verde_ok else R.color.rojo_error
            holder.etRespuesta.setTextColor(
                ContextCompat.getColor(holder.itemView.context, colorRes)
            )
        } ?: run {
            holder.etRespuesta.setTextColor(
                ContextCompat.getColor(holder.itemView.context, android.R.color.black)
            )
        }

        holder.etRespuesta.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                val texto = holder.etRespuesta.text.toString()
                pregunta.respuestaUsuario = texto.toIntOrNull()
            }
        }
    }

    fun calcularAciertos(): Int = preguntas.count { it.esCorrecta == true }
}
