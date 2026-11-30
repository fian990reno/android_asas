package com.example.myapplication.ui.countdown

import android.net.Uri
import android.os.Bundle
import android.os.CountDownTimer
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import coil.load
import com.example.myapplication.R
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.ActivityCountdownBinding
import kotlinx.coroutines.launch

class CountdownActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCountdownBinding
    private var timer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCountdownBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val gameId = intent.getIntExtra("GAME_ID", 1)

        binding.btnBack.setOnClickListener { finish() }

        loadGame(gameId)
    }

    private fun loadGame(gameId: Int) {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideGameRepository(this@CountdownActivity)
            val game = repo.getGameById(gameId) ?: return@launch

            binding.tvGameTitle.text = game.title
            binding.tvReleaseDate.text = "Expected Release: ${game.releaseDate ?: "2025-06-15"}"

            if (game.coverImage.startsWith("android.resource://")) {
                binding.ivGameCover.setImageURI(Uri.parse(game.coverImage))
            } else if (game.coverImage.isNotBlank()) {
                binding.ivGameCover.load(game.coverImage) {
                    crossfade(true)
                    placeholder(R.drawable.cover_game_3)
                }
            } else {
                binding.ivGameCover.setImageResource(R.drawable.cover_game_3)
            }

            startTimer()
        }
    }

    private fun startTimer() {
        // 14 days timer demo in millis
        val totalMillis = (14L * 24 * 60 * 60 + 8L * 3600 + 45L * 60 + 30L) * 1000L

        timer?.cancel()
        timer = object : CountDownTimer(totalMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = (millisUntilFinished / 1000) % 60
                val minutes = (millisUntilFinished / (1000 * 60)) % 60
                val hours = (millisUntilFinished / (1000 * 60 * 60)) % 24
                val days = millisUntilFinished / (1000 * 60 * 60 * 24)

                binding.countdownTimer.tvDays.text = String.format("%02d", days)
                binding.countdownTimer.tvHours.text = String.format("%02d", hours)
                binding.countdownTimer.tvMinutes.text = String.format("%02d", minutes)
                binding.countdownTimer.tvSeconds.text = String.format("%02d", seconds)
            }

            override fun onFinish() {
                binding.countdownTimer.tvDays.text = "00"
                binding.countdownTimer.tvHours.text = "00"
                binding.countdownTimer.tvMinutes.text = "00"
                binding.countdownTimer.tvSeconds.text = "00"
            }
        }.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}
