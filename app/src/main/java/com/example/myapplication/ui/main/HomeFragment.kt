package com.example.myapplication.ui.main

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import coil.load
import com.example.myapplication.MainActivity
import com.example.myapplication.R
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.FragmentHomeBinding
import com.example.myapplication.domain.model.Game
import com.example.myapplication.ui.adapter.CategoryAdapter
import com.example.myapplication.ui.adapter.GameAdapter
import com.example.myapplication.ui.detail.GameDetailActivity
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var latestGamesAdapter: GameAdapter
    private lateinit var upcomingGamesAdapter: GameAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val gameRepository = ServiceLocator.provideGameRepository(requireContext())

        categoryAdapter = CategoryAdapter { category ->
            (activity as? MainActivity)?.selectTab(R.id.nav_catalog)
        }
        binding.rvCategories.adapter = categoryAdapter

        latestGamesAdapter = GameAdapter(
            onGameClick = { openGameDetail(it.id) },
            onWishlistClick = { toggleWishlist(it) }
        )
        binding.rvLatestGames.adapter = latestGamesAdapter

        upcomingGamesAdapter = GameAdapter(
            onGameClick = { openGameDetail(it.id) },
            onWishlistClick = { toggleWishlist(it) }
        )
        binding.rvUpcomingGames.adapter = upcomingGamesAdapter

        binding.tvViewAllLatest.setOnClickListener {
            (activity as? MainActivity)?.selectTab(R.id.nav_catalog)
        }
        binding.tvViewAllUpcoming.setOnClickListener {
            (activity as? MainActivity)?.selectTab(R.id.nav_catalog)
        }

        loadData()
    }

    private fun loadData() {
        val gameRepository = ServiceLocator.provideGameRepository(requireContext())
        lifecycleScope.launch {
            val categories = gameRepository.getCategories()
            categoryAdapter.submitList(categories)

            val featuredGames = gameRepository.getFeaturedGames()
            val heroGame = featuredGames.firstOrNull() ?: gameRepository.getGames().firstOrNull()

            heroGame?.let { game ->
                binding.featuredGame.tvFeaturedTitle.text = game.title
                binding.featuredGame.tvFeaturedGenre.text = game.genre
                binding.featuredGame.tvFeaturedRating.text = game.rating.toString()
                if (game.coverImage.startsWith("android.resource://")) {
                    binding.featuredGame.ivFeaturedCover.setImageURI(Uri.parse(game.coverImage))
                } else if (game.coverImage.isNotBlank()) {
                    binding.featuredGame.ivFeaturedCover.load(game.coverImage) {
                        crossfade(true)
                        placeholder(R.drawable.hero_banner)
                    }
                } else {
                    binding.featuredGame.ivFeaturedCover.setImageResource(R.drawable.hero_banner)
                }

                binding.featuredGame.cvFeaturedGame.setOnClickListener {
                    openGameDetail(game.id)
                }
            }

            val latest = gameRepository.getLatestReleases()
            latestGamesAdapter.submitList(latest)

            val upcoming = gameRepository.getUpcomingReleases()
            upcomingGamesAdapter.submitList(upcoming)
        }
    }

    private fun toggleWishlist(game: Game) {
        val gameRepository = ServiceLocator.provideGameRepository(requireContext())
        lifecycleScope.launch {
            gameRepository.toggleWishlist(game.id)
            loadData()
        }
    }

    private fun openGameDetail(gameId: Int) {
        val intent = Intent(requireContext(), GameDetailActivity::class.java).apply {
            putExtra("GAME_ID", gameId)
        }
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
