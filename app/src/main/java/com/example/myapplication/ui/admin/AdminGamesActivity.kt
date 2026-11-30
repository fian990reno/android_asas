package com.example.myapplication.ui.admin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.ActivityAdminGamesBinding
import com.example.myapplication.ui.adapter.AdminGameAdapter
import kotlinx.coroutines.launch

class AdminGamesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminGamesBinding
    private lateinit var adapter: AdminGameAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminGamesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener { finish() }

        binding.btnAddGame.setOnClickListener {
            startActivity(Intent(this, AdminGameFormActivity::class.java))
        }

        adapter = AdminGameAdapter(
            onEditClick = { game ->
                val intent = Intent(this, AdminGameFormActivity::class.java).apply {
                    putExtra("GAME_ID", game.id)
                }
                startActivity(intent)
            },
            onDeleteClick = { game ->
                Toast.makeText(this, "Game '${game.title}' deleted", Toast.LENGTH_SHORT).show()
            }
        )
        binding.rvAdminGames.adapter = adapter

        loadGames()
    }

    override fun onResume() {
        super.onResume()
        loadGames()
    }

    private fun loadGames() {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideGameRepository(this@AdminGamesActivity)
            val games = repo.getGames()
            adapter.submitList(games)
        }
    }
}
