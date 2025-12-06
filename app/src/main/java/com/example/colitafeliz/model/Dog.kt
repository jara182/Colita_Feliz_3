package com.example.colitafeliz.model
import kotlinx.serialization.Serializable

@Serializable
data class Dog(
    val id: String,
    val name: String,
    val breed: String,
    val ageYears: Int,
    val ownerName: String,
    val avatarUrl: String? = null
)