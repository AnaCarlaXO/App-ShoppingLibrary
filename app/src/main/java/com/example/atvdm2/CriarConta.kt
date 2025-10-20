package com.example.atvdm2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class CriarConta : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_criar_conta)

        setupConfirmButton()
        setupBackButton()
    }

    private fun setupConfirmButton() {
        val confirmButton = findViewById<Button>(R.id.button_confirm)

        confirmButton.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    private fun setupBackButton() {
        val backButton = findViewById<ImageButton>(R.id.button_back)

        backButton.setOnClickListener {
            startActivity(Intent(this, Login::class.java))
            finish()
        }
    }
}