package com.urzuasset.gui.ui.editor

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.urzuasset.gui.databinding.ActivityEditorBinding

class EditorActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEditorBinding
    private var uassetUri: Uri? = null
    private var uexpUri: Uri? = null

    private val pickUasset = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uassetUri = uri
        ensurePair()
    }

    private val pickUexp = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uexpUri = uri
        ensurePair()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.statusText.setOnClickListener {
            pickUasset.launch("*/*")
            pickUexp.launch("*/*")
        }
    }

    private fun ensurePair() {
        if (uassetUri == null || uexpUri == null) {
            binding.statusText.text = "UAsset ve UEXP birlikte seçilmeli"
            return
        }

        binding.statusText.text = "Eşleşme hazır: düzenleme aktif"
        Toast.makeText(this, "Çift dosya yüklendi", Toast.LENGTH_SHORT).show()
    }
}
