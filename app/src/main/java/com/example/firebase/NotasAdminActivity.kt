package com.example.firebase

import android.app.AlertDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore


class NotasAdminActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private lateinit var listView: ListView
    private val listaDatos = ArrayList<String>()
    private val listaIds = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notas_admin)

        listView = findViewById(R.id.listViewNotas)
        cargarNotas()

        listView.setOnItemClickListener { _, _, position, _ ->
            val id = listaIds[position]
            val notaTexto = listaDatos[position]

            val opciones = arrayOf("Actualizar", "Eliminar")
            AlertDialog.Builder(this)
                .setTitle("Acción para $notaTexto")
                .setItems(opciones) { _, which ->
                    when (which) {
                        0 -> mostrarDialogoActualizar(id)
                        1 -> eliminarNota(id)
                    }
                }.show()
        }
    }

    private fun cargarNotas() {
        listaDatos.clear()
        listaIds.clear()
        db.collection("notas").get().addOnSuccessListener { result ->
            for (doc in result) {
                val est = doc.getString("estudiante") ?: ""
                val mat = doc.getString("materia") ?: ""
                val nota = doc.getDouble("nota") ?: 0.0
                listaDatos.add("$est - $mat : $nota")
                listaIds.add(doc.id)
            }
            val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, listaDatos)
            listView.adapter = adapter
        }
    }

    private fun mostrarDialogoActualizar(id: String) {
        val input = EditText(this)
        input.hint = "Nueva nota (0-10)"
        AlertDialog.Builder(this)
            .setTitle("Actualizar Nota")
            .setView(input)
            .setPositiveButton("Guardar") { _, _ ->
                val nuevaNota = input.text.toString().toDoubleOrNull()
                if (nuevaNota != null && nuevaNota in 0.0..10.0) {
                    db.collection("notas").document(id).update("nota", nuevaNota)
                    Toast.makeText(this, "Nota actualizada", Toast.LENGTH_SHORT).show()
                    cargarNotas()
                } else {
                    Toast.makeText(this, "Ingrese un valor válido entre 0 y 10", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun eliminarNota(id: String) {
        db.collection("notas").document(id).delete()
        Toast.makeText(this, "Nota eliminada", Toast.LENGTH_SHORT).show()
        cargarNotas()
    }
}
