package com.example.myapplication.ui.admin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.ActivityAdminReportsBinding
import kotlinx.coroutines.launch

class AdminReportsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminReportsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminReportsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener { finish() }

        loadReports()
    }

    private fun loadReports() {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideAdminRepository(this@AdminReportsActivity)
            val reports = repo.getReports()

            binding.tvTotalVisitors.text = String.format("%,d", reports.totalVisitors)
            binding.tvTotalDownloads.text = String.format("%,d", reports.totalDownloads)

            val distText = reports.categoryDistribution.entries.joinToString("\n") {
                "${it.key}: ${it.value}%"
            }
            binding.tvGenreStats.text = distText
        }
    }
}
