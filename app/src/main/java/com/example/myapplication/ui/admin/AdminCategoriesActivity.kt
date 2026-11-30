package com.example.myapplication.ui.admin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.ActivityAdminCategoriesBinding
import com.example.myapplication.ui.adapter.AdminCategoryAdapter
import kotlinx.coroutines.launch

class AdminCategoriesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminCategoriesBinding
    private lateinit var adapter: AdminCategoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminCategoriesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener { finish() }

        adapter = AdminCategoryAdapter { category ->
            lifecycleScope.launch {
                val repo = ServiceLocator.provideAdminRepository(this@AdminCategoriesActivity)
                repo.deleteCategory(category.id)
                Toast.makeText(this@AdminCategoriesActivity, "Deleted ${category.name}", Toast.LENGTH_SHORT).show()
                loadCategories()
            }
        }
        binding.rvAdminCategories.adapter = adapter

        binding.btnAddCategory.setOnClickListener {
            val name = binding.etCategoryName.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "Enter category name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            lifecycleScope.launch {
                val repo = ServiceLocator.provideAdminRepository(this@AdminCategoriesActivity)
                repo.addCategory(name)
                binding.etCategoryName.setText("")
                Toast.makeText(this@AdminCategoriesActivity, "Category added", Toast.LENGTH_SHORT).show()
                loadCategories()
            }
        }

        loadCategories()
    }

    private fun loadCategories() {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideAdminRepository(this@AdminCategoriesActivity)
            val categories = repo.getCategories()
            adapter.submitList(categories)
        }
    }
}
