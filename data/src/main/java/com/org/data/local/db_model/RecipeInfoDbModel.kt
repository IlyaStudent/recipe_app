package com.org.data.local.db_model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "recipe_info",
)
data class RecipeInfoDbModel(
    @PrimaryKey val id: Int,
    val image: String,
    val imageType: String,
    val title: String,
    val readyInMinutes: Int,
    val servings: Int,
    val sourceUrl: String,
    val vegetarian: Boolean,
    val vegan: Boolean,
    val glutenFree: Boolean,
    val dairyFree: Boolean,
    val veryHealthy: Boolean,
    val cheap: Boolean,
    val veryPopular: Boolean,
    val sustainable: Boolean,
    val weightWatcherSmartPoints: Int,
    val gaps: String,
    val aggregateLikes: Int,
    val healthScore: Double,
    val pricePerServing: Double,
    val summary: String,
    val dishTypes: String,
    val instructions: String,
    val spoonacularScore: Double,
)