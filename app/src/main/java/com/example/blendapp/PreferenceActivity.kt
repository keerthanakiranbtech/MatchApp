package com.example.blendapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PreferenceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preference)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val group = findViewById<RadioGroup>(R.id.genreGroup)
        val saveBtn = findViewById<Button>(R.id.saveBtn)

        val session = SessionManager(this)

        saveBtn.setOnClickListener {
            val selectedId = group.checkedRadioButtonId

            if (selectedId != -1) {
                val radio = findViewById<RadioButton>(selectedId)
                session.saveGenre(radio.text.toString())
                Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Select a genre", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}