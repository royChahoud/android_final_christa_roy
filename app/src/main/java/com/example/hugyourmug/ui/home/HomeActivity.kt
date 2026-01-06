package com.example.hugyourmug.ui.home

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import com.example.hugyourmug.R
import com.example.hugyourmug.viewmodel.MenuViewModel

class HomeActivity : ComponentActivity() {

    private val menuViewModel: MenuViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val tvCategories = findViewById<TextView>(R.id.tvCategories)
        val progress = findViewById<ProgressBar>(R.id.progressCategories)

        menuViewModel.loading.observe(this) { isLoading ->
            progress.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        menuViewModel.categories.observe(this) { list ->
            if (list.isEmpty()) {
                tvCategories.text = "No categories found."
            } else {
                tvCategories.text = list.joinToString(separator = "\n") { "• ${it.name}" }
            }
        }

        menuViewModel.error.observe(this) { err ->
            if (!err.isNullOrBlank()) {
                Toast.makeText(this, err, Toast.LENGTH_LONG).show()
            }
        }

        menuViewModel.loadCategories()
    }
}
