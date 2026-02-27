package com.urzuasset.gui.data

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class KeyAuthService(
    private val baseUrl: String = "https://panel.com.tr/api"
) {
    private val client = OkHttpClient()

    fun validateKey(key: String): Boolean {
        val payload = JSONObject().put("key", key).toString()
        val req = Request.Builder()
            .url("$baseUrl/validate")
            .post(payload.toRequestBody("application/json".toMediaType()))
            .build()

        client.newCall(req).execute().use { response ->
            return response.isSuccessful
        }
    }
}
