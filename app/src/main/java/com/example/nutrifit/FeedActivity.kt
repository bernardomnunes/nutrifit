package com.example.nutrifit

import android.content.Intent // Certifique-se de que o Intent está importado
import android.os.Bundle
import android.widget.Button // Importe a classe Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class FeedActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feed)

        val toolbar = findViewById<Toolbar>(R.id.toolbar_feed)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        // --- CÓDIGO A SER ADICIONADO ---
        // 1. Encontre o botão pelo ID que você deu no XML
        val btnCriarReceita = findViewById<Button>(R.id.btnCriarReceita)

        // 2. Defina o que acontece ao clicar
        btnCriarReceita.setOnClickListener {
            val intent = Intent(this, CriarReceitaActivity::class.java)
            startActivity(intent)
        }
        // --- FIM DO CÓDIGO ADICIONADO ---
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
