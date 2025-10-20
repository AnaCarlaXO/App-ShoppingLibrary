package com.example.atvdm2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class Carrinho : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_carrinho)

        setupAppBar()
        setupBottomNavigation()
    }

    private fun setupAppBar() {
        val backButton = findViewById<ImageButton>(R.id.button_back)
        backButton.setOnClickListener {
            startActivity(Intent(this, Home::class.java))
            finish()
        }
    }

    private fun setupBottomNavigation() {
        val bottomNavView = findViewById<BottomNavigationView>(R.id.bottom_navigation_bar)

        bottomNavView.menu.findItem(R.id.nav_shopping)?.isChecked = true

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
                R.id.nav_profile -> {
                    startActivity(Intent(this, Perfil::class.java))
                    true
                }
                R.id.nav_shopping -> true
                else -> false
            }
        }
    }
}