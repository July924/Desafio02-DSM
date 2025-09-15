package com.example.firebase
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class RegistrarNotaActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_nota)

        val txtEstudiante = findViewById<EditText>(R.id.txtEstudiante)
        val txtMateria = findViewById<EditText>(R.id.txtMateria)
        val txtGrado = findViewById<EditText>(R.id.txtGrado)
        val txtNota = findViewById<EditText>(R.id.txtNota)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarNota)

        btnGuardar.setOnClickListener {
            val estudiante = txtEstudiante.text.toString()
            val materia = txtMateria.text.toString()
            val grado = txtGrado.text.toString()
            val nota = txtNota.text.toString()

            if (estudiante.isEmpty() || materia.isEmpty() || grado.isEmpty() || nota.isEmpty()) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
            } else {
                val valorNota = nota.toDouble()
                if (valorNota < 0 || valorNota > 10) {
                    Toast.makeText(this, "Nota debe estar entre 0 y 10", Toast.LENGTH_SHORT).show()
                } else {
                    val registro = hashMapOf(
                        "estudiante" to estudiante,
                        "materia" to materia,
                        "grado" to grado,
                        "nota" to valorNota
                    )
                    db.collection("notas").add(registro)
                    Toast.makeText(this, "Nota guardada", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}
