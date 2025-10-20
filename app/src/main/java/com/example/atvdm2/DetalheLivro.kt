package com.example.atvdm2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class DetalheLivro : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhe_livro)

        setupAppBarActions()
        setupBuyButton()
    }

    private fun setupAppBarActions() {
        val backButton = findViewById<ImageButton>(R.id.button_back)
        backButton.setOnClickListener {
            startActivity(Intent(this, Home::class.java))
            finish()
        }
    }

    private fun setupBuyButton() {
        val buyButton = findViewById<Button>(R.id.button_buy)
        buyButton.setOnClickListener {
            startActivity(Intent(this, Carrinho::class.java))
        }
    }
}