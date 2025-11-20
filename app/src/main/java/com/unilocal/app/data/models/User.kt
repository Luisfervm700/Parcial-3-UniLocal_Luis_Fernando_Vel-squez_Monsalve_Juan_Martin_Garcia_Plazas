package com.unilocal.app.data.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val id: String,
    val name: String,
    val username: String,
    val email: String,
    val city: String,
    val role: UserRole
) : Parcelable

enum class UserRole {
    USER,
    MODERATOR
}