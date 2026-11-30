package com.example.myapplication.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import coil.load
import com.example.myapplication.R
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.ActivityGameDetailBinding
import com.example.myapplication.domain.model.Game
import com.example.myapplication.ui.adapter.ScreenshotAdapter
import com.example.myapplication.ui.countdown.CountdownActivity
import kotlinx.coroutines.launch

class GameDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGameDetailBinding
    private lateinit var screenshotAdapter: ScreenshotAdapter
    private var currentGame: Game? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val gameId = intent.getIntExtra("GAME_ID", 1)

        screenshotAdapter = ScreenshotAdapter()
        binding.rvScreenshots.adapter = screenshotAdapter

        binding.btnBack.setOnClickListener { finish() }

        binding.btnWishlistDetail.setOnClickListener {
            currentGame?.let { game ->
                lifecycleScope.launch {
                    val repo = ServiceLocator.provideGameRepository(this@GameDetailActivity)
                    val isWishlisted = repo.toggleWishlist(game.id)
                    updateWishlistButton(isWishlisted)
                }
            }
        }

        binding.btnGoToCountdown.setOnClickListener {
            currentGame?.let { game ->
                val intent = Intent(this, CountdownActivity::class.java).apply {
                    putExtra("GAME_ID", game.id)
                }
                startActivity(intent)
            }
        }

        loadGameDetails(gameId)
    }

    private fun loadGameDetails(gameId: Int) {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideGameRepository(this@GameDetailActivity)
            val game = repo.getGameById(gameId) ?: return@launch
            currentGame = game

            binding.tvDetailTitle.text = game.title
            binding.tvDetailDeveloper.text = game.developer
            binding.tvDetailRating.text = "${game.rating} (${game.reviewCount} reviews)"
            binding.tvDetailDescription.text = game.description

            if (game.isUpcoming) {
                binding.tvDetailStatus.text = "UPCOMING"
                binding.tvDetailStatus.setBackgroundResource(R.drawable.bg_status_upcoming)
                binding.tvDetailStatus.setTextColor(ContextCompat.getColor(this@GameDetailActivity, R.color.status_upcoming))
                binding.btnGoToCountdown.visibility = View.VISIBLE
            } else {
                binding.tvDetailStatus.text = "RELEASED"
                binding.tvDetailStatus.setBackgroundResource(R.drawable.bg_status_released)
                binding.tvDetailStatus.setTextColor(ContextCompat.getColor(this@GameDetailActivity, R.color.status_released))
                binding.btnGoToCountdown.visibility = View.GONE
            }

            if (game.coverImage.startsWith("android.resource://")) {
                binding.ivDetailCover.setImageURI(Uri.parse(game.coverImage))
            } else if (game.coverImage.isNotBlank()) {
                binding.ivDetailCover.load(game.coverImage) {
                    crossfade(true)
                    placeholder(R.drawable.cover_game_1)
                }
            } else {
                binding.ivDetailCover.setImageResource(R.drawable.cover_game_1)
            }

            updateWishlistButton(game.isWishlisted)
            screenshotAdapter.submitList(game.screenshots)
        }
    }

    private fun updateWishlistButton(isWishlisted: Boolean) {
        if (isWishlisted) {
            binding.btnWishlistDetail.setImageResource(R.drawable.ic_heart_filled)
            binding.btnWishlistDetail.imageTintList = null
        } else {
            binding.btnWishlistDetail.setImageResource(R.drawable.ic_heart)
            binding.btnWishlistDetail.setColorFilter(ContextCompat.getColor(this, R.color.text_primary))
        }
    }
}
