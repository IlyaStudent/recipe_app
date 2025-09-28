package com.org.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RecipeDTO(
    @SerialName("id")
    val id: Int = 0,
    @SerialName("title")
    val title: String = "",
    @SerialName("image")
    val imageUrl: String = "",
    @SerialName("readyInMinutes")
    val readyInMinutes: Int = 0,
    @SerialName("servings")
    val servings: Int = 0,
    @SerialName("summary")
    val summary: String = "",
    @SerialName("dishTypes")
    val dishTypes: List<String> = listOf<String>(),
    @SerialName("spoonacularScore")
    val spoonacularScore: Double = 0.0,
)