package com.org.domain.entity

data class RecipeEntity(
    val id: Int,
    val title: String,
    val imageUrl: String,
    val readyInMinutes: Int,
    val servings: Int,
    val summary: String,
    val dishTypes: List<String>,
    val spoonacularScore: Double,
)
