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

class RegisterActivity : ComponentActivity() {

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etEmail = findViewById<EditText>(R.id.etRegEmail)
        val etPassword = findViewById<EditText>(R.id.etRegPassword)
        val etConfirm = findViewById<EditText>(R.id.etRegConfirm)

        val tvEmailError = findViewById<TextView>(R.id.tvRegEmailError)
        val tvPasswordError = findViewById<TextView>(R.id.tvRegPasswordError)
        val tvConfirmError = findViewById<TextView>(R.id.tvRegConfirmError)

        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnBack = findViewById<Button>(R.id.btnBackToLogin)
        val progress = findViewById<ProgressBar>(R.id.progressRegister)

        fun hideErrors() {
            tvEmailError.visibility = View.GONE
            tvPasswordError.visibility = View.GONE
            tvConfirmError.visibility = View.GONE
        }

        fun showEmailError(msg: String) {
            tvEmailError.text = msg
            tvEmailError.visibility = View.VISIBLE
        }

        fun showPasswordError(msg: String) {
            tvPasswordError.text = msg
            tvPasswordError.visibility = View.VISIBLE
        }

        fun showConfirmError(msg: String) {
            tvConfirmError.text = msg
            tvConfirmError.visibility = View.VISIBLE
        }

        fun isValidEmail(email: String): Boolean =
            android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()

        btnBack.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        btnRegister.setOnClickListener {
            hideErrors()

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirm = etConfirm.text.toString().trim()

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

            if (confirm.isEmpty()) {
                showConfirmError("Confirm your password")
                ok = false
            } else if (confirm != password) {
                showConfirmError("Passwords do not match")
                ok = false
            }

            if (ok) viewModel.register(email, password)
        }

        viewModel.loading.observe(this) { isLoading ->
            progress.visibility = if (isLoading) View.VISIBLE else View.GONE
            btnRegister.isEnabled = !isLoading
            btnBack.isEnabled = !isLoading
        }

        viewModel.result.observe(this) { (success, message) ->
            if (success) {
                Toast.makeText(this, "Account created ☕", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, message ?: "Register failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
