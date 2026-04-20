package com.example.blendapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LikedActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_liked)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val likedText = findViewById<TextView>(R.id.likedText)
        val session = SessionManager(this)

        likedText.text = "Liked: " + session.getLiked()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}