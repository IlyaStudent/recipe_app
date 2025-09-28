package com.org.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RecipeInfoDTO(
    @SerialName("id")
    val id: Int = 0,
    @SerialName("image")
    val image: String = "",
    @SerialName("imageType")
    val imageType: String = "",
    @SerialName("title")
    val title: String = "",
    @SerialName("readyInMinutes")
    val readyInMinutes: Int = 0,
    @SerialName("servings")
    val servings: Int = 0,
    @SerialName("sourceUrl")
    val sourceUrl: String = "",
    @SerialName("vegetarian")
    val vegetarian: Boolean = false,
    @SerialName("vegan")
    val vegan: Boolean = false,
    @SerialName("glutenFree")
    val glutenFree: Boolean = false,
    @SerialName("dairyFree")
    val dairyFree: Boolean = false,
    @SerialName("veryHealthy")
    val veryHealthy: Boolean = false,
    @SerialName("cheap")
    val cheap: Boolean = false,
    @SerialName("veryPopular")
    val veryPopular: Boolean = false,
    @SerialName("sustainable")
    val sustainable: Boolean = false,
    @SerialName("weightWatcherSmartPoints")
    val weightWatcherSmartPoints: Int = 0,
    @SerialName("gaps")
    val gaps: String = "",
    @SerialName("aggregateLikes")
    val aggregateLikes: Int = 0,
    @SerialName("healthScore")
    val healthScore: Double = 0.0,
    @SerialName("pricePerServing")
    val pricePerServing: Double = 0.0,
    @SerialName("summary")
    val summary: String = "",
    @SerialName("dishTypes")
    val dishTypes: List<String> = emptyList(),
    @SerialName("instructions")
    val instructions: String = "",
    @SerialName("spoonacularScore")
    val spoonacularScore: Double = 0.0,
)