package com.example.blendapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val userText = findViewById<TextView>(R.id.userText)
        val genreText = findViewById<TextView>(R.id.genreText)

        val session = SessionManager(this)

        userText.text = "Username: " + session.getUsername()
        genreText.text = "Genre: " + session.getGenre()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}