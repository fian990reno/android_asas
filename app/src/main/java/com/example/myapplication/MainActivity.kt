package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.ui.auth.LoginActivity
import com.example.myapplication.ui.main.CatalogFragment
import com.example.myapplication.ui.main.GameFinderFragment
import com.example.myapplication.ui.main.HomeFragment
import com.example.myapplication.ui.main.ProfileFragment
import com.example.myapplication.ui.main.WishlistFragment
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sessionManager = ServiceLocator.provideSessionManager(this)

        lifecycleScope.launch {
            val token = sessionManager.authToken.firstOrNull()
            if (token == null) {
                startActivity(Intent(this@MainActivity, LoginActivity::class.java))
                finish()
                return@launch
            }
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bottomNav = binding.bottomNavLayout.bottomNavigationView

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    replaceFragment(HomeFragment())
                    true
                }
                R.id.nav_catalog -> {
                    replaceFragment(CatalogFragment())
                    true
                }
                R.id.nav_game_finder -> {
                    replaceFragment(GameFinderFragment())
                    true
                }
                R.id.nav_wishlist -> {
                    replaceFragment(WishlistFragment())
                    true
                }
                R.id.nav_profile -> {
                    replaceFragment(ProfileFragment())
                    true
                }
                else -> false
            }
        }

        if (savedInstanceState == null) {
            bottomNav.selectedItemId = R.id.nav_home
        }
    }

    fun selectTab(itemId: Int) {
        binding.bottomNavLayout.bottomNavigationView.selectedItemId = itemId
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
