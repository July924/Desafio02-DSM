package com.example.firebase

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class RegistrarEstudianteActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_estudiante)

        val txtNombre = findViewById<EditText>(R.id.txtNombre)
        val txtEdad = findViewById<EditText>(R.id.txtEdad)
        val txtDireccion = findViewById<EditText>(R.id.txtDireccion)
        val txtTelefono = findViewById<EditText>(R.id.txtTelefono)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarEst)

        btnGuardar.setOnClickListener {
            val nombre = txtNombre.text.toString()
            val edad = txtEdad.text.toString()
            val direccion = txtDireccion.text.toString()
            val telefono = txtTelefono.text.toString()

            if (nombre.isEmpty() || edad.isEmpty() || direccion.isEmpty() || telefono.isEmpty()) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
            } else {
                val estudiante = hashMapOf(
                    "nombre" to nombre,
                    "edad" to edad,
                    "direccion" to direccion,
                    "telefono" to telefono
                )
                db.collection("estudiantes").add(estudiante)
                Toast.makeText(this, "Estudiante registrado", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
