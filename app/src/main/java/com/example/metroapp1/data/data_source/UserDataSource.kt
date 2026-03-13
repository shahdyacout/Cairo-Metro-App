package com.example.metroapp1.data.data_source

import android.content.Context
import android.content.SharedPreferences
import com.example.metroapp1.domain.model.User
import com.google.gson.Gson

class UserDataSource(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveUser(user: User) {
        val json = gson.toJson(user)
        prefs.edit().putString(user.email, json).apply()
    }

    fun getUser(email: String): User? {
        val json = prefs.getString(email, null) ?: return null
        return gson.fromJson(json, User::class.java)
    }
}