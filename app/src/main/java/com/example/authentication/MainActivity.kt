package com.example.authentication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.example.authentication.model.RegisterRequest
import com.example.authentication.network.RetrofitClient

class MainActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var etUsername: EditText
    private lateinit var etPhone: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var btnSignUp: Button
    private lateinit var tvSignIn: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etFullName        = findViewById(R.id.etFullName)
        etUsername        = findViewById(R.id.etUsername)
        etPhone           = findViewById(R.id.etPhone)
        etEmail           = findViewById(R.id.etEmail)
        etPassword        = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        btnSignUp         = findViewById(R.id.btnSignUp)
        tvSignIn          = findViewById(R.id.tvSignIn)

        btnSignUp.setOnClickListener { handleSignUp() }

        tvSignIn.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun handleSignUp() {
        val name     = etFullName.text.toString().trim()
        val username = etUsername.text.toString().trim()
        val phone    = etPhone.text.toString().trim()
        val email    = etEmail.text.toString().trim()
        val password = etPassword.text.toString()
        val confirm  = etConfirmPassword.text.toString()

        // Validation
        if (name.isEmpty() || username.isEmpty() || phone.isEmpty() ||
            email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Enter a valid email address", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.length < 8) {
            Toast.makeText(this, "Password must be at least 8 characters", Toast.LENGTH_SHORT).show()
            return
        }

        if (password != confirm) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            return
        }

        // API call
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.api.register(
                    RegisterRequest(
                        fullName = name,
                        username = username,
                        phone    = phone,
                        email    = email,
                        password = password
                    )
                )

                if (response.isSuccessful) {
                    Toast.makeText(
                        this@MainActivity,
                        "Account created! Please sign in.",
                        Toast.LENGTH_SHORT
                    ).show()
                    startActivity(Intent(this@MainActivity, LoginActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Registration failed: ${response.message()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } catch (e: Exception) {
                Toast.makeText(
                    this@MainActivity,
                    "Network error: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}