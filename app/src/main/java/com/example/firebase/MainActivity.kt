package com.example.firebase
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnEst = findViewById<Button>(R.id.btnRegistrarEstudiante)
        val btnNota = findViewById<Button>(R.id.btnRegistrarNota)
        val btnListar = findViewById<Button>(R.id.btnListar)

        btnEst.setOnClickListener {
            startActivity(Intent(this, RegistrarEstudianteActivity::class.java))
        }
        btnNota.setOnClickListener {
            startActivity(Intent(this, RegistrarNotaActivity::class.java))
        }
        btnListar.setOnClickListener {
            startActivity(Intent(this, ListarActivity::class.java))
        }
    }
}
