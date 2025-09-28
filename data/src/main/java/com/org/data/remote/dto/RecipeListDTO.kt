package com.org.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RecipeListDTO(
    @SerialName("number")
    val number: Int = 0,
    @SerialName("offset")
    val offset: Int = 0,
    @SerialName("results")
    val results: List<RecipeDTO> = listOf(),
    @SerialName("totalResults")
    val totalResults: Int = 0
)