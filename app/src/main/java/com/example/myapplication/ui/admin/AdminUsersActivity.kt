package com.example.myapplication.ui.admin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.ActivityAdminUsersBinding
import com.example.myapplication.ui.adapter.AdminUserAdapter
import kotlinx.coroutines.launch

class AdminUsersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminUsersBinding
    private lateinit var adapter: AdminUserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminUsersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener { finish() }

        adapter = AdminUserAdapter()
        binding.rvAdminUsers.adapter = adapter

        loadUsers()
    }

    private fun loadUsers() {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideAdminRepository(this@AdminUsersActivity)
            val users = repo.getUsers()
            adapter.submitList(users)
        }
    }
}
