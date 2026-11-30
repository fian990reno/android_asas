package com.example.myapplication.ui.admin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.ActivityAdminHomepageBinding
import kotlinx.coroutines.launch

class AdminHomepageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminHomepageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminHomepageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener { finish() }

        loadSettings()

        binding.btnSaveHomepage.setOnClickListener {
            val title = binding.etHeroTitle.text.toString().trim()
            val desc = binding.etHeroDescription.text.toString().trim()

            lifecycleScope.launch {
                val repo = ServiceLocator.provideAdminRepository(this@AdminHomepageActivity)
                repo.updateHomepageSettings(title, desc)
                Toast.makeText(this@AdminHomepageActivity, "Homepage updated!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    private fun loadSettings() {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideAdminRepository(this@AdminHomepageActivity)
            val settings = repo.getHomepageSettings()
            binding.etHeroTitle.setText(settings.heroTitle)
            binding.etHeroDescription.setText(settings.heroDescription)
        }
    }
}
