package com.example.atvdm2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class Perfil : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        setupLogoutButton()
        setupBottomNavigation()
    }

    private fun setupLogoutButton() {
        val logoutButton = findViewById<Button>(R.id.btn_sair)

        logoutButton.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    private fun setupBottomNavigation() {
        val bottomNavView = findViewById<BottomNavigationView>(R.id.bottom_navigation_bar)

        bottomNavView.menu.findItem(R.id.nav_profile)?.isChecked = true

        bottomNavView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, Home::class.java))
                    true
                }
                R.id.nav_categories -> {
                    startActivity(Intent(this, Categorias::class.java))
                    true
                }
                R.id.nav_favorites -> {
                    startActivity(Intent(this, Favorites::class.java))
                    true
                }
                R.id.nav_shopping -> {
                    startActivity(Intent(this, Carrinho::class.java))
                    true
                }
                R.id.nav_profile -> true

                else -> false
            }
        }
    }
}