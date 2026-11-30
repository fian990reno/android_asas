package com.example.myapplication.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.myapplication.R
import com.example.myapplication.databinding.ItemWishlistBinding
import com.example.myapplication.domain.model.Game

class WishlistAdapter(
    private val onGameClick: (Game) -> Unit,
    private val onRemoveClick: (Game) -> Unit
) : ListAdapter<Game, WishlistAdapter.WishlistViewHolder>(WishlistDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WishlistViewHolder {
        val binding = ItemWishlistBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WishlistViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WishlistViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class WishlistViewHolder(private val binding: ItemWishlistBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(game: Game) {
            binding.tvWishlistTitle.text = game.title
            binding.tvWishlistGenre.text = game.genre
            binding.tvWishlistDeveloper.text = game.developer

            if (game.coverImage.startsWith("android.resource://")) {
                binding.ivWishlistCover.setImageURI(android.net.Uri.parse(game.coverImage))
            } else if (game.coverImage.isNotBlank()) {
                binding.ivWishlistCover.load(game.coverImage) {
                    crossfade(true)
                    placeholder(R.drawable.cover_game_1)
                }
            } else {
                binding.ivWishlistCover.setImageResource(R.drawable.cover_game_1)
            }

            binding.root.setOnClickListener { onGameClick(game) }
            binding.btnRemoveWishlist.setOnClickListener { onRemoveClick(game) }
        }
    }

    class WishlistDiffCallback : DiffUtil.ItemCallback<Game>() {
        override fun areItemsTheSame(oldItem: Game, newItem: Game): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Game, newItem: Game): Boolean = oldItem == newItem
    }
}
