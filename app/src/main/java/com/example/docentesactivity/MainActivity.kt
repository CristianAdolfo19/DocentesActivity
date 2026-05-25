package com.example.docentesactivity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnDocentes = findViewById<Button>(R.id.btnDocentes)

        btnDocentes.setOnClickListener {

            val intento = Intent(this, DocentesActivity::class.java)
            startActivity(intento)

        }
    }
}
