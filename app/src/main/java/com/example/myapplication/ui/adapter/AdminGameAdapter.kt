package com.example.myapplication.ui.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.myapplication.R
import com.example.myapplication.databinding.ItemAdminGameBinding
import com.example.myapplication.domain.model.Game

class AdminGameAdapter(
    private val onEditClick: (Game) -> Unit,
    private val onDeleteClick: (Game) -> Unit
) : ListAdapter<Game, AdminGameAdapter.AdminGameViewHolder>(AdminGameDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdminGameViewHolder {
        val binding = ItemAdminGameBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AdminGameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AdminGameViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class AdminGameViewHolder(private val binding: ItemAdminGameBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(game: Game) {
            binding.tvGameTitle.text = game.title
            binding.tvGameDeveloper.text = game.developer

            if (game.coverImage.startsWith("android.resource://")) {
                binding.ivGameCover.setImageURI(Uri.parse(game.coverImage))
            } else if (game.coverImage.isNotBlank()) {
                binding.ivGameCover.load(game.coverImage) {
                    crossfade(true)
                    placeholder(R.drawable.cover_game_1)
                }
            } else {
                binding.ivGameCover.setImageResource(R.drawable.cover_game_1)
            }

            binding.btnEditGame.setOnClickListener { onEditClick(game) }
            binding.btnDeleteGame.setOnClickListener { onDeleteClick(game) }
        }
    }

    class AdminGameDiffCallback : DiffUtil.ItemCallback<Game>() {
        override fun areItemsTheSame(oldItem: Game, newItem: Game): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Game, newItem: Game): Boolean = oldItem == newItem
    }
}
