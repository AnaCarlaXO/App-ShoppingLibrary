package com.example.atvdm2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class Favorites : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favoritos)

        setupAppBar()
        setupBottomNavigation()
        setupSelectAllListener()
    }

    private fun setupAppBar() {
        val backButton = findViewById<ImageButton>(R.id.button_back)
        backButton?.setOnClickListener {
            startActivity(Intent(this, Home::class.java))
            finish()
        }
    }

    private fun setupBottomNavigation() {
        val bottomNavView = findViewById<BottomNavigationView>(R.id.bottom_navigation_bar)

        bottomNavView?.let { navView ->
            navView.menu.findItem(R.id.nav_favorites)?.isChecked = true

            navView.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_home -> {
                        startActivity(Intent(this, Home::class.java))
                        true
                    }
                    R.id.nav_categories -> {
                        startActivity(Intent(this, Categorias::class.java))
                        true
                    }
                    R.id.nav_shopping -> {
                        startActivity(Intent(this, Carrinho::class.java))
                        true
                    }
                    R.id.nav_profile -> {
                        startActivity(Intent(this, Perfil::class.java))
                        true
                    }
                    R.id.nav_favorites -> true
                    else -> false
                }
            }
        }
    }

    private fun setupSelectAllListener() {
        val selectAllText = findViewById<TextView>(R.id.text_select_all)
        val favoritesContainer = findViewById<LinearLayout>(R.id.favorites_list_container)

        selectAllText?.setOnClickListener {
            val isChecked = (it as TextView).tag != "checked"

            favoritesContainer?.let { container ->
                for (i in 0 until container.childCount) {
                    val itemLayout = container.getChildAt(i) as? View

                    val radioButton = itemLayout?.findViewById<RadioButton>(R.id.radio_select)
                    radioButton?.isChecked = isChecked
                }
            }

            it.tag = if (isChecked) "checked" else "unchecked"
            (it as TextView).text = if (isChecked) "Deselecionar todos" else "Selecionar todos"
        }
    }
}