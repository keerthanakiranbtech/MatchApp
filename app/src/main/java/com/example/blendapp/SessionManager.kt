package com.example.blendapp

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("BlendAppSession", Context.MODE_PRIVATE)

    fun saveUser(username: String, password: String) {
        val editor = sharedPreferences.edit()
        editor.putString("username", username)
        editor.putString("password", password)
        editor.apply()
    }

    fun getUsername(): String? {
        return sharedPreferences.getString("username", null)
    }

    fun getPassword(): String? {
        return sharedPreferences.getString("password", null)
    }

    fun saveGenre(genre: String) {
        val editor = sharedPreferences.edit()
        editor.putString("genre", genre)
        editor.apply()
    }

    fun getGenre(): String? {
        return sharedPreferences.getString("genre", null)
    }

    fun saveLiked(username: String) {
        val editor = sharedPreferences.edit()
        editor.putString("liked_user", username)
        editor.apply()
    }

    fun getLiked(): String? {
        return sharedPreferences.getString("liked_user", null)
    }
}