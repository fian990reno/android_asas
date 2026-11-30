package com.example.myapplication.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.R
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.FragmentGameFinderBinding
import com.example.myapplication.ui.adapter.GameAdapter
import com.example.myapplication.ui.detail.GameDetailActivity
import com.google.android.material.chip.Chip
import kotlinx.coroutines.launch

class GameFinderFragment : Fragment() {

    private var _binding: FragmentGameFinderBinding? = null
    private val binding get() = _binding!!

    private lateinit var recommendationsAdapter: GameAdapter

    private val genreOptions = listOf("Sci-Fi", "Action RPG", "Adventure", "Strategy", "Indie")
    private val moodOptions = listOf("Challenging", "Dark", "Relaxing", "Fast-paced", "Puzzling")
    private val styleOptions = listOf("Exploration", "Combat", "Puzzle", "Story Rich", "Tactical")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameFinderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recommendationsAdapter = GameAdapter(
            onGameClick = { game ->
                val intent = Intent(requireContext(), GameDetailActivity::class.java).apply {
                    putExtra("GAME_ID", game.id)
                }
                startActivity(intent)
            },
            onWishlistClick = { game ->
                lifecycleScope.launch {
                    val repo = ServiceLocator.provideGameRepository(requireContext())
                    repo.toggleWishlist(game.id)
                }
            }
        )
        binding.rvRecommendations.adapter = recommendationsAdapter

        setupChips()

        binding.btnFindGames.setOnClickListener {
            performRecommendationSearch()
        }
    }

    private fun setupChips() {
        genreOptions.forEach { text ->
            binding.cgGenres.addView(createChip(text))
        }
        moodOptions.forEach { text ->
            binding.cgMoods.addView(createChip(text))
        }
        styleOptions.forEach { text ->
            binding.cgStyles.addView(createChip(text))
        }
    }

    private fun createChip(text: String): Chip {
        return Chip(requireContext()).apply {
            this.text = text
            isCheckable = true
            setChipBackgroundColorResource(R.color.bg_card)
            setTextColor(ContextCompat.getColor(context, R.color.text_primary))
            chipCornerRadius = 24f
            checkedIconTint = ContextCompat.getColorStateList(context, R.color.purple_primary)
        }
    }

    private fun getSelectedChipsText(chipGroup: com.google.android.material.chip.ChipGroup): List<String> {
        val selectedText = mutableListOf<String>()
        for (i in 0 until chipGroup.childCount) {
            val chip = chipGroup.getChildAt(i) as? Chip
            if (chip?.isChecked == true) {
                selectedText.add(chip.text.toString())
            }
        }
        return selectedText
    }

    private fun performRecommendationSearch() {
        val selectedGenres = getSelectedChipsText(binding.cgGenres)
        val selectedMoods = getSelectedChipsText(binding.cgMoods)
        val selectedStyles = getSelectedChipsText(binding.cgStyles)

        lifecycleScope.launch {
            val repo = ServiceLocator.provideGameRepository(requireContext())
            val games = repo.getRecommendations(selectedGenres, selectedMoods, selectedStyles)
            binding.tvRecommendationsHeader.visibility = View.VISIBLE
            recommendationsAdapter.submitList(games)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
