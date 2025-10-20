package com.example.atvdm2

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        setupBottomNavigation()
        setupBookCardListeners()
    }

    private fun setupBottomNavigation() {
        val bottomNavView = findViewById<BottomNavigationView>(R.id.bottom_navigation_bar)

        bottomNavView.menu.findItem(R.id.nav_home)?.isChecked = true

        bottomNavView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true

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
                R.id.nav_shopping -> {
                    startActivity(Intent(this, Carrinho::class.java))
                    true
                }
                else -> false
            }
        }
    }

    private fun setupBookCardListeners() {
        val bookClickListener = View.OnClickListener {
            startActivity(Intent(this, DetalheLivro::class.java))
        }

        findViewById<View>(R.id.book_item_1)?.setOnClickListener(bookClickListener)
        findViewById<View>(R.id.book_item_2)?.setOnClickListener(bookClickListener)
        findViewById<View>(R.id.book_item_3)?.setOnClickListener(bookClickListener)
        findViewById<View>(R.id.book_item_4)?.setOnClickListener(bookClickListener)
    }
}