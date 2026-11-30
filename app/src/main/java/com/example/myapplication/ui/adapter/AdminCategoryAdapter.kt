package com.example.myapplication.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemAdminCategoryBinding
import com.example.myapplication.domain.model.Category

class AdminCategoryAdapter(
    private val onDeleteClick: (Category) -> Unit
) : ListAdapter<Category, AdminCategoryAdapter.AdminCategoryViewHolder>(AdminCategoryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdminCategoryViewHolder {
        val binding = ItemAdminCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AdminCategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AdminCategoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class AdminCategoryViewHolder(private val binding: ItemAdminCategoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(category: Category) {
            binding.tvCategoryName.text = category.name
            binding.btnDeleteCategory.setOnClickListener { onDeleteClick(category) }
        }
    }

    class AdminCategoryDiffCallback : DiffUtil.ItemCallback<Category>() {
        override fun areItemsTheSame(oldItem: Category, newItem: Category): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Category, newItem: Category): Boolean = oldItem == newItem
    }
}
