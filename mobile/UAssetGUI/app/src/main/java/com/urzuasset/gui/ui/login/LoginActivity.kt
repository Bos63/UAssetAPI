package com.urzuasset.gui.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.urzuasset.gui.data.KeyAuthService
import com.urzuasset.gui.databinding.ActivityLoginBinding
import com.urzuasset.gui.ui.main.MainActivity
import com.urzuasset.gui.util.SessionStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var store: SessionStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        store = SessionStore(this)

        if (store.hasKey()) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        binding.loginButton.setOnClickListener {
            val key = binding.keyInput.text?.toString()?.trim().orEmpty()
            if (key.isEmpty()) {
                binding.keyLayout.error = "Key zorunlu"
                return@setOnClickListener
            }
            binding.keyLayout.error = null
            lifecycleScope.launch {
                val ok = withContext(Dispatchers.IO) { KeyAuthService().validateKey(key) }
                if (ok) {
                    store.saveKey(key)
                    startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this@LoginActivity, "Geçersiz key", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
