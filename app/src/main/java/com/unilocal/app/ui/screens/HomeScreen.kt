package com.unilocal.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.unilocal.app.ui.components.PlaceCard
import com.unilocal.app.ui.components.SearchAndFilter
import com.unilocal.app.ui.viewmodel.UniLocalViewModel

@Composable
fun HomeScreen(
    viewModel: UniLocalViewModel,
    onNavigate: (String) -> Unit
) {
    val places by viewModel.places.collectAsState()
    val favorites by viewModel.favorites.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Search and Filter Section
        SearchAndFilter(
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it },
            selectedCategory = selectedCategory,
            onCategorySelected = { selectedCategory = it }
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Places List
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(places.filter { place ->
                val matchesSearch = searchQuery.isEmpty() || 
                    place.name.contains(searchQuery, ignoreCase = true) ||
                    place.description.contains(searchQuery, ignoreCase = true)
                
                val matchesCategory = selectedCategory == null || 
                    place.category.name.equals(selectedCategory, ignoreCase = true)
                
                matchesSearch && matchesCategory
            }) { place ->
                PlaceCard(
                    place = place,
                    isFavorite = favorites.contains(place.id),
                    onToggleFavorite = { viewModel.toggleFavorite(place.id) },
                    onClick = {
                        viewModel.selectPlace(place)
                        onNavigate("place_detail")
                    }
                )
            }
        }
    }
}