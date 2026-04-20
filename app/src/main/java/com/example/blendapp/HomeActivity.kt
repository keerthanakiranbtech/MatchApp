package com.example.blendapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        findViewById<Button>(R.id.prefBtn).setOnClickListener {
            startActivity(Intent(this, PreferenceActivity::class.java))
        }

        findViewById<Button>(R.id.matchBtn).setOnClickListener {
            startActivity(Intent(this, MatchActivity::class.java))
        }

        findViewById<Button>(R.id.likedBtn).setOnClickListener {
            startActivity(Intent(this, LikedActivity::class.java))
        }

        findViewById<Button>(R.id.profileBtn).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}