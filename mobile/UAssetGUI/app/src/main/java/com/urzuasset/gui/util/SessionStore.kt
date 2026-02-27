package com.urzuasset.gui.util

import android.content.Context

class SessionStore(context: Context) {
    private val prefs = context.getSharedPreferences("uassetgui", Context.MODE_PRIVATE)

    fun saveKey(key: String) = prefs.edit().putString("key", key).apply()
    fun hasKey(): Boolean = !prefs.getString("key", null).isNullOrBlank()
}
