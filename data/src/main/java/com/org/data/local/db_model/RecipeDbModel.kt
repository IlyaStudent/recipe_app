package com.org.data.local.db_model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "recipes",
)
data class RecipeDbModel(
    @PrimaryKey val id: Int,
    val title: String,
    val imageUrl: String,
    val readyInMinutes: Int,
    val servings: Int,
    val summary: String,
    val dishTypes: String,
    val spoonacularScore: Double,
)
