package com.unilocal.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.unilocal.app.data.models.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UniLocalViewModel : ViewModel() {
    
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()
    
    private val _places = MutableStateFlow<List<Place>>(emptyList())
    val places: StateFlow<List<Place>> = _places.asStateFlow()
    
    private val _favorites = MutableStateFlow<Set<String>>(emptySet())
    val favorites: StateFlow<Set<String>> = _favorites.asStateFlow()
    
    private val _selectedPlace = MutableStateFlow<Place?>(null)
    val selectedPlace: StateFlow<Place?> = _selectedPlace.asStateFlow()
    
    init {
        loadMockData()
    }
    
    private fun loadMockData() {
        _places.value = listOf(
            Place(
                id = "1",
                name = "Café Central",
                description = "Un acogedor café en el centro de la ciudad con especialidades de café colombiano y postres artesanales.",
                category = PlaceCategory.CAFE,
                images = listOf("https://images.unsplash.com/photo-1521017432531-fbd92d768814?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHwxfHxjb2ZmZWUlMjBzaG9wJTIwaW50ZXJpb3J8ZW58MXx8fHwxNzU2ODg3ODU4fDA&ixlib=rb-4.1.0&q=80&w=1080"),
                schedule = "Lun-Vie: 7:00-22:00, Sáb-Dom: 8:00-23:00",
                phone = "+57 301 234 5678",
                address = "Calle 10 #15-23, Centro",
                latitude = 4.6097,
                longitude = -74.0817,
                rating = 4.5,
                reviewCount = 127,
                status = PlaceStatus.APPROVED,
                createdBy = "user1",
                createdAt = "2024-01-15"
            ),
            Place(
                id = "2",
                name = "Restaurante La Abuela",
                description = "Comida tradicional colombiana preparada con recetas familiares. Ambiente familiar y acogedor.",
                category = PlaceCategory.RESTAURANT,
                images = listOf("https://images.unsplash.com/photo-1544997872-62aabbe63823?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHwxfHxsb2NhbCUyMHJlc3RhdXJhbnQlMjBmb29kfGVufDF8fHx8MTc1NjgxNTMzMnww&ixlib=rb-4.1.0&q=80&w=1080"),
                schedule = "Lun-Dom: 11:00-21:00",
                phone = "+57 312 345 6789",
                address = "Carrera 7 #12-45, La Candelaria",
                latitude = 4.5981,
                longitude = -74.0758,
                rating = 4.7,
                reviewCount = 89,
                status = PlaceStatus.APPROVED,
                createdBy = "user2",
                createdAt = "2024-02-10"
            ),
            Place(
                id = "3",
                name = "Hotel Boutique Colonial",
                description = "Hotel boutique en edificio colonial restaurado. Combina historia y comodidad moderna.",
                category = PlaceCategory.HOTEL,
                images = listOf("https://images.unsplash.com/photo-1625244724120-1fd1d34d00f6?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHwxfHxob3RlbCUyMGxvYmJ5fGVufDF8fHx8MTc1NjkzODkwNXww&ixlib=rb-4.1.0&q=80&w=1080"),
                schedule = "24 horas",
                phone = "+57 320 456 7890",
                address = "Calle 11 #8-15, Centro Histórico",
                latitude = 4.6012,
                longitude = -74.0785,
                rating = 4.3,
                reviewCount = 56,
                status = PlaceStatus.APPROVED,
                createdBy = "user3",
                createdAt = "2024-01-28"
            )
        )
    }
    
    fun login(email: String, password: String): Boolean {
        // Mock login logic
        if (email == "admin@unilocal.com" && password == "admin123") {
            _currentUser.value = User(
                id = "mod1",
                name = "Administrador",
                username = "admin",
                email = email,
                city = "Bogotá",
                role = UserRole.MODERATOR
            )
            return true
        } else if (email == "user@unilocal.com" && password == "user123") {
            _currentUser.value = User(
                id = "user1",
                name = "Usuario Demo",
                username = "userdemo",
                email = email,
                city = "Bogotá",
                role = UserRole.USER
            )
            return true
        }
        return false
    }
    
    fun logout() {
        _currentUser.value = null
    }
    
    fun selectPlace(place: Place) {
        _selectedPlace.value = place
    }
    
    fun toggleFavorite(placeId: String) {
        viewModelScope.launch {
            val currentFavorites = _favorites.value.toMutableSet()
            if (currentFavorites.contains(placeId)) {
                currentFavorites.remove(placeId)
            } else {
                currentFavorites.add(placeId)
            }
            _favorites.value = currentFavorites
        }
    }
    
    fun register(name: String, username: String, email: String, city: String, password: String): Boolean {
        // Mock registration logic
        val newUser = User(
            id = "user_${System.currentTimeMillis()}",
            name = name,
            username = username,
            email = email,
            city = city,
            role = UserRole.USER
        )
        _currentUser.value = newUser
        return true
    }
    
    fun getFavorites(): List<Place> {
        return _places.value.filter { _favorites.value.contains(it.id) }
    }
}