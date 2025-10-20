package com.example.atvdm2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val loginButton = findViewById<Button>(R.id.button_login)
        val createAccountButton = findViewById<Button>(R.id.button_create_account)
        val forgotPasswordText = findViewById<TextView>(R.id.text_forgot_password)

        loginButton.setOnClickListener {
            startActivity(Intent(this, Home::class.java))
            finish()
        }

        createAccountButton.setOnClickListener {
            startActivity(Intent(this, CriarConta::class.java))
        }

        forgotPasswordText.setOnClickListener {
            startActivity(Intent(this, RecuperarSenha::class.java))
        }
    }
}