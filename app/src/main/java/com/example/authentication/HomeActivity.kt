package com.example.authentication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var tvUserName: TextView
    private lateinit var btnSignOut: Button
    private lateinit var btnNew: LinearLayout
    private lateinit var btnHistory: LinearLayout
    private lateinit var btnFavorites: LinearLayout
    private lateinit var btnProfile: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        tvUserName    = findViewById(R.id.tvUserName)
        btnSignOut    = findViewById(R.id.btnSignOut)
        btnNew        = findViewById(R.id.btnNew)
        btnHistory    = findViewById(R.id.btnHistory)
        btnFavorites  = findViewById(R.id.btnFavorites)
        btnProfile    = findViewById(R.id.btnProfile)

        // Load saved user name from SharedPreferences
        val prefs = getSharedPreferences("auth", MODE_PRIVATE)
        val name  = prefs.getString("fullName", "User")
        tvUserName.text = name

        btnSignOut.setOnClickListener {
            // Clear saved token and name
            prefs.edit().clear().apply()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        btnNew.setOnClickListener {
            Toast.makeText(this, "New tapped", Toast.LENGTH_SHORT).show()
        }

        btnHistory.setOnClickListener {
            Toast.makeText(this, "History tapped", Toast.LENGTH_SHORT).show()
        }

        btnFavorites.setOnClickListener {
            Toast.makeText(this, "Favorites tapped", Toast.LENGTH_SHORT).show()
        }

        btnProfile.setOnClickListener {
            Toast.makeText(this, "Profile tapped", Toast.LENGTH_SHORT).show()
        }
    }
}