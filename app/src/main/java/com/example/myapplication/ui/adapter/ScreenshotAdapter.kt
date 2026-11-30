package com.example.myapplication.ui.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.myapplication.R
import com.example.myapplication.databinding.ItemScreenshotBinding
import com.example.myapplication.domain.model.Screenshot

class ScreenshotAdapter : ListAdapter<Screenshot, ScreenshotAdapter.ScreenshotViewHolder>(ScreenshotDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScreenshotViewHolder {
        val binding = ItemScreenshotBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ScreenshotViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ScreenshotViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ScreenshotViewHolder(private val binding: ItemScreenshotBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(screenshot: Screenshot) {
            if (screenshot.imageUrl.startsWith("android.resource://")) {
                binding.ivScreenshot.setImageURI(Uri.parse(screenshot.imageUrl))
            } else if (screenshot.imageUrl.isNotBlank()) {
                binding.ivScreenshot.load(screenshot.imageUrl) {
                    crossfade(true)
                    placeholder(R.drawable.hero_banner)
                }
            } else {
                binding.ivScreenshot.setImageResource(R.drawable.hero_banner)
            }
        }
    }

    class ScreenshotDiffCallback : DiffUtil.ItemCallback<Screenshot>() {
        override fun areItemsTheSame(oldItem: Screenshot, newItem: Screenshot): Boolean = oldItem.imageUrl == newItem.imageUrl
        override fun areContentsTheSame(oldItem: Screenshot, newItem: Screenshot): Boolean = oldItem == newItem
    }
}
