package com.example.blendapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MatchActivity : AppCompatActivity() {

    private lateinit var matchText: TextView
    private lateinit var likeBtn: Button
    private lateinit var dislikeBtn: Button

    private var currentIndex = 0
    private lateinit var profiles: List<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_match)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        matchText = findViewById(R.id.matchText)
        likeBtn = findViewById(R.id.likeBtn)
        dislikeBtn = findViewById(R.id.dislikeBtn)

        val session = SessionManager(this)
        val genre = session.getGenre()

        // 🎯 Create multiple profiles based on genre
        profiles = when (genre) {
            "Rock" -> listOf(
                "John, 22 🎸\nLoves rock concerts",
                "Emma, 21 🎶\nGuitarist and band lover",
                "Ryan, 23 🤘\nHeavy metal fan"
            )
            "Hip-Hop" -> listOf(
                "Mike, 21 🎤\nRap and beats lover",
                "Sara, 22 🎧\nHip-hop dancer",
                "Chris, 24 🔥\nFreestyle rapper"
            )
            else -> listOf(
                "Alex, 20 🎧\nPop music fan",
                "Lily, 21 🎵\nLoves playlists",
                "Noah, 22 🎼\nConcert goer"
            )
        }

        showProfile()

        // ❤️ Like
        likeBtn.setOnClickListener {
            session.saveLiked(profiles[currentIndex])
            Toast.makeText(this, "Liked ❤️", Toast.LENGTH_SHORT).show()
            nextProfile()
        }

        // ❌ Dislike
        dislikeBtn.setOnClickListener {
            Toast.makeText(this, "Skipped ❌", Toast.LENGTH_SHORT).show()
            nextProfile()
        }
    }

    private fun showProfile() {
        if (currentIndex < profiles.size) {
            matchText.text = profiles[currentIndex]
        } else {
            matchText.text = "No more matches 😢"
            likeBtn.isEnabled = false
            dislikeBtn.isEnabled = false
        }
    }

    private fun nextProfile() {
        currentIndex++
        showProfile()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}