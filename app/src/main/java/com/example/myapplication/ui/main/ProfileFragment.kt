package com.example.myapplication.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.DialogEditProfileBinding
import com.example.myapplication.databinding.FragmentProfileBinding
import com.example.myapplication.ui.admin.AdminDashboardActivity
import com.example.myapplication.ui.auth.LoginActivity
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val authRepository = ServiceLocator.provideAuthRepository(requireContext())

        lifecycleScope.launch {
            val name = authRepository.userName.firstOrNull() ?: "Pixel Gamer"
            val email = authRepository.userEmail.firstOrNull() ?: "user@pixelforge.com"
            val role = authRepository.userRole.firstOrNull() ?: "user"

            binding.tvUserName.text = name
            binding.tvUserEmail.text = email
            binding.tvUserRole.text = role.uppercase()

            if (role.lowercase() == "admin") {
                binding.btnAdminDashboard.visibility = View.VISIBLE
            } else {
                binding.btnAdminDashboard.visibility = View.GONE
            }
        }

        binding.btnEditProfile.setOnClickListener {
            showEditUsernameDialog()
        }

        binding.btnAdminDashboard.setOnClickListener {
            startActivity(Intent(requireContext(), AdminDashboardActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            lifecycleScope.launch {
                authRepository.logout()
                startActivity(Intent(requireContext(), LoginActivity::class.java))
                requireActivity().finishAffinity()
            }
        }
    }

    private fun showEditUsernameDialog() {
        val dialogBinding = DialogEditProfileBinding.inflate(layoutInflater)
        val currentName = binding.tvUserName.text.toString()
        dialogBinding.etEditUsername.setText(currentName)

        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogBinding.root)
            .create()

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        dialogBinding.btnCancelEdit.setOnClickListener {
            dialog.dismiss()
        }

        dialogBinding.btnSaveUsername.setOnClickListener {
            val newName = dialogBinding.etEditUsername.text.toString().trim()
            if (newName.isEmpty()) {
                Toast.makeText(requireContext(), "Username cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val authRepository = ServiceLocator.provideAuthRepository(requireContext())
            lifecycleScope.launch {
                authRepository.updateUserName(newName)
                binding.tvUserName.text = newName
                Toast.makeText(requireContext(), "Username updated successfully!", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }
        }

        dialog.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
