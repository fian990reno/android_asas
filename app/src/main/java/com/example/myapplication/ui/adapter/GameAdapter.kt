package com.example.myapplication.ui.adapter

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.myapplication.R
import com.example.myapplication.databinding.ItemGameCardBinding
import com.example.myapplication.domain.model.Game

class GameAdapter(
    private val onGameClick: (Game) -> Unit,
    private val onWishlistClick: ((Game) -> Unit)? = null
) : ListAdapter<Game, GameAdapter.GameViewHolder>(GameDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val binding = ItemGameCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class GameViewHolder(private val binding: ItemGameCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(game: Game) {
            binding.tvGameTitle.text = game.title
            binding.tvGameCategory.text = game.categoryName
            binding.tvGameRating.text = game.rating.toString()

            if (game.isUpcoming) {
                binding.tvStatusBadge.text = "UPCOMING"
                binding.tvStatusBadge.setBackgroundResource(R.drawable.bg_status_upcoming)
                binding.tvStatusBadge.setTextColor(ContextCompat.getColor(binding.root.context, R.color.status_upcoming))
            } else {
                binding.tvStatusBadge.text = "RELEASED"
                binding.tvStatusBadge.setBackgroundResource(R.drawable.bg_status_released)
                binding.tvStatusBadge.setTextColor(ContextCompat.getColor(binding.root.context, R.color.status_released))
            }

            if (game.coverImage.startsWith("android.resource://")) {
                binding.ivGameCover.setImageURI(android.net.Uri.parse(game.coverImage))
            } else if (game.coverImage.isNotBlank()) {
                binding.ivGameCover.load(game.coverImage) {
                    crossfade(true)
                    placeholder(R.drawable.cover_game_1)
                }
            } else {
                binding.ivGameCover.setImageResource(R.drawable.cover_game_1)
            }

            if (game.isWishlisted) {
                binding.btnWishlistToggle.setImageResource(R.drawable.ic_heart_filled)
                binding.btnWishlistToggle.imageTintList = null
            } else {
                binding.btnWishlistToggle.setImageResource(R.drawable.ic_heart)
                binding.btnWishlistToggle.imageTintList = ColorStateList.valueOf(
                    ContextCompat.getColor(binding.root.context, R.color.text_primary)
                )
            }

            binding.root.setOnClickListener { onGameClick(game) }
            binding.btnWishlistToggle.setOnClickListener { onWishlistClick?.invoke(game) }
        }
    }

    class GameDiffCallback : DiffUtil.ItemCallback<Game>() {
        override fun areItemsTheSame(oldItem: Game, newItem: Game): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Game, newItem: Game): Boolean = oldItem == newItem
    }
}
