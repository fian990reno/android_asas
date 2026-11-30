package com.example.myapplication.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.FragmentWishlistBinding
import com.example.myapplication.ui.adapter.WishlistAdapter
import com.example.myapplication.ui.detail.GameDetailActivity
import kotlinx.coroutines.launch

class WishlistFragment : Fragment() {

    private var _binding: FragmentWishlistBinding? = null
    private val binding get() = _binding!!

    private lateinit var wishlistAdapter: WishlistAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWishlistBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        wishlistAdapter = WishlistAdapter(
            onGameClick = { game ->
                val intent = Intent(requireContext(), GameDetailActivity::class.java).apply {
                    putExtra("GAME_ID", game.id)
                }
                startActivity(intent)
            },
            onRemoveClick = { game ->
                lifecycleScope.launch {
                    val repo = ServiceLocator.provideGameRepository(requireContext())
                    repo.toggleWishlist(game.id)
                    loadWishlist()
                }
            }
        )
        binding.rvWishlist.adapter = wishlistAdapter

        loadWishlist()
    }

    override fun onResume() {
        super.onResume()
        loadWishlist()
    }

    private fun loadWishlist() {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideGameRepository(requireContext())
            val wishlist = repo.getWishlist()
            if (wishlist.isEmpty()) {
                binding.layoutEmptyWishlist.visibility = View.VISIBLE
                binding.rvWishlist.visibility = View.GONE
            } else {
                binding.layoutEmptyWishlist.visibility = View.GONE
                binding.rvWishlist.visibility = View.VISIBLE
                wishlistAdapter.submitList(wishlist)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
