package com.example.myapplication.ui.main

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.core.di.ServiceLocator
import com.example.myapplication.databinding.FragmentCatalogBinding
import com.example.myapplication.ui.adapter.CategoryAdapter
import com.example.myapplication.ui.adapter.GameAdapter
import com.example.myapplication.ui.detail.GameDetailActivity
import kotlinx.coroutines.launch

class CatalogFragment : Fragment() {

    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!

    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var catalogGameAdapter: GameAdapter
    private var selectedCategoryId: Int = 1
    private var searchQuery: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        categoryAdapter = CategoryAdapter { category ->
            selectedCategoryId = category.id
            filterGames()
        }
        binding.rvCatalogCategories.adapter = categoryAdapter

        catalogGameAdapter = GameAdapter(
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
                    filterGames()
                }
            }
        )
        binding.rvCatalogGames.adapter = catalogGameAdapter

        binding.searchBar.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchQuery = s?.toString() ?: ""
                filterGames()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        loadCategories()
        filterGames()
    }

    private fun loadCategories() {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideGameRepository(requireContext())
            val categories = repo.getCategories()
            categoryAdapter.submitList(categories)
        }
    }

    private fun filterGames() {
        lifecycleScope.launch {
            val repo = ServiceLocator.provideGameRepository(requireContext())
            val games = repo.getGames(
                search = searchQuery,
                categoryId = if (selectedCategoryId == 1) null else selectedCategoryId
            )
            catalogGameAdapter.submitList(games)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
