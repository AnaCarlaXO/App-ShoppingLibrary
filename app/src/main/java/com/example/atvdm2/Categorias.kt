package com.example.atvdm2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class Categorias : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_categorias)

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        val bottomNavView = findViewById<BottomNavigationView>(R.id.bottom_navigation_bar)

        bottomNavView.menu.findItem(R.id.nav_categories)?.isChecked = true

        bottomNavView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, Home::class.java))
                    true
                }
                R.id.nav_categories -> true

                R.id.nav_favorites -> {
                    startActivity(Intent(this, Favorites::class.java))
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, Perfil::class.java))
                    true
                }
                R.id.nav_shopping -> {
                    startActivity(Intent(this, Carrinho::class.java))
                    true
                }
                else -> false
            }
        }
    }
}