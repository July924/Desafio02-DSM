package com.example.firebase

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class ListarActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private lateinit var listView: ListView
    private val listaDatos = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listar)

        listView = findViewById(R.id.listViewDatos)

        cargarDatos()
    }

    private fun cargarDatos() {
        db.collection("estudiantes").get().addOnSuccessListener { resultEstudiantes ->
            for (docEst in resultEstudiantes) {
                val nombre = docEst.getString("nombre") ?: ""
                val edad = docEst.getString("edad") ?: ""
                val direccion = docEst.getString("direccion") ?: ""
                val telefono = docEst.getString("telefono") ?: ""

                // Ahora traemos las notas de este estudiante
                db.collection("notas")
                    .whereEqualTo("estudiante", nombre)
                    .get()
                    .addOnSuccessListener { resultNotas ->
                        val notasTexto = StringBuilder()
                        for (notaDoc in resultNotas) {
                            val materia = notaDoc.getString("materia") ?: ""
                            val grado = notaDoc.getString("grado") ?: ""
                            val nota = notaDoc.getDouble("nota") ?: 0.0

                            notasTexto.append("\n- $materia ($grado): $nota")
                        }

                        val texto = "📌 $nombre\nEdad: $edad\nDir: $direccion\nTel: $telefono\nNotas:$notasTexto"
                        listaDatos.add(texto)

                        // Actualizamos el ListView
                        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, listaDatos)
                        listView.adapter = adapter
                    }
            }
        }
    }
}
