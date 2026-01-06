package com.example.hugyourmug.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import com.example.hugyourmug.R
import com.example.hugyourmug.viewmodel.AuthViewModel

class LoginActivity : ComponentActivity() {

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        val tvEmailError = findViewById<TextView>(R.id.tvEmailError)
        val tvPasswordError = findViewById<TextView>(R.id.tvPasswordError)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnGoToRegister = findViewById<Button>(R.id.btnGoToRegister)
        val progress = findViewById<ProgressBar>(R.id.progressLogin)

        fun hideErrors() {
            tvEmailError.visibility = View.GONE
            tvPasswordError.visibility = View.GONE
        }

        fun showEmailError(msg: String) {
            tvEmailError.text = msg
            tvEmailError.visibility = View.VISIBLE
        }

        fun showPasswordError(msg: String) {
            tvPasswordError.text = msg
            tvPasswordError.visibility = View.VISIBLE
        }

        fun isValidEmail(email: String): Boolean =
            android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()

        btnLogin.setOnClickListener {
            hideErrors()

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            var ok = true

            if (email.isEmpty()) {
                showEmailError("Email is required")
                ok = false
            } else if (!isValidEmail(email)) {
                showEmailError("Invalid email format")
                ok = false
            }

            if (password.isEmpty()) {
                showPasswordError("Password is required")
                ok = false
            } else if (password.length < 6) {
                showPasswordError("Password must be at least 6 characters")
                ok = false
            }

            if (ok) {
                viewModel.login(email, password)
            }
        }

        btnGoToRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        viewModel.loading.observe(this) { isLoading ->
            progress.visibility = if (isLoading) View.VISIBLE else View.GONE
            btnLogin.isEnabled = !isLoading
            btnGoToRegister.isEnabled = !isLoading
        }

        viewModel.result.observe(this) { (success, message) ->
            if (success) {
                Toast.makeText(this, "Login successful ☕", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, com.example.hugyourmug.ui.home.HomeActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, message ?: "Login failed", Toast.LENGTH_SHORT).show()
            }

        }
    }
}
