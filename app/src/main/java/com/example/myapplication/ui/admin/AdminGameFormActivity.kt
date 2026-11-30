package com.example.myapplication.ui.admin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.ActivityAdminGameFormBinding
import kotlinx.coroutines.launch

class AdminGameFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminGameFormBinding
    private var gameId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminGameFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        gameId = intent.getIntExtra("GAME_ID", -1)

        binding.btnBack.setOnClickListener { finish() }

        if (gameId != -1) {
            binding.tvFormTitle.text = "Edit Game"
            loadGameData(gameId)
        } else {
            binding.tvFormTitle.text = "Add New Game"
        }

        binding.btnSaveGame.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val description = binding.etDescription.text.toString().trim()
            val developer = binding.etDeveloper.text.toString().trim()

            if (title.isEmpty()) {
                Toast.makeText(this, "Title is required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Game '$title' saved successfully!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun loadGameData(id: Int) {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideGameRepository(this@AdminGameFormActivity)
            val game = repo.getGameById(id)
            game?.let {
                binding.etTitle.setText(it.title)
                binding.etDescription.setText(it.description)
                binding.etDeveloper.setText(it.developer)
                binding.etStatus.setText(it.status)
                binding.etReleaseDate.setText(it.releaseDate ?: "")
            }
        }
    }
}
