package com.unilocal.app.data.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Place(
    val id: String,
    val name: String,
    val description: String,
    val category: PlaceCategory,
    val images: List<String>,
    val schedule: String,
    val phone: String,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val rating: Double,
    val reviewCount: Int,
    val status: PlaceStatus,
    val createdBy: String,
    val moderatedBy: String? = null,
    val createdAt: String
) : Parcelable

enum class PlaceCategory {
    RESTAURANT,
    CAFE,
    FASTFOOD,
    MUSEUM,
    HOTEL
}

enum class PlaceStatus {
    PENDING,
    APPROVED,
    REJECTED
}