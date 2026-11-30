package com.example.myapplication.ui.admin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.ActivityAdminDashboardBinding
import kotlinx.coroutines.launch

class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener { finish() }

        binding.btnNavGames.setOnClickListener {
            startActivity(Intent(this, AdminGamesActivity::class.java))
        }

        binding.btnNavCategories.setOnClickListener {
            startActivity(Intent(this, AdminCategoriesActivity::class.java))
        }

        binding.btnNavHomepage.setOnClickListener {
            startActivity(Intent(this, AdminHomepageActivity::class.java))
        }

        binding.btnNavUsers.setOnClickListener {
            startActivity(Intent(this, AdminUsersActivity::class.java))
        }

        binding.btnNavReports.setOnClickListener {
            startActivity(Intent(this, AdminReportsActivity::class.java))
        }

        loadDashboardStats()
    }

    private fun loadDashboardStats() {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideAdminRepository(this@AdminDashboardActivity)
            val stats = repo.getDashboardStats()
            binding.tvStatTotalGames.text = stats.totalGames.toString()
            binding.tvStatTotalCategories.text = stats.totalCategories.toString()
            binding.tvStatTotalUsers.text = stats.totalUsers.toString()
            binding.tvStatTotalWishlists.text = stats.totalWishlists.toString()
        }
    }
}
