package com.org.data.mapper

import com.org.data.local.db_model.RecipeDbModel
import com.org.data.local.db_model.RecipeInfoDbModel
import com.org.data.remote.dto.RecipeDTO
import com.org.data.remote.dto.RecipeInfoDTO
import com.org.data.remote.dto.RecipeListDTO
import com.org.domain.entity.RecipeEntity
import com.org.domain.entity.RecipeInfoEntity
import com.org.domain.entity.RecipeListEntity

fun List<String>.serializeListString(): String {
    return joinToString(
        prefix = "\"",
        separator = "\",\"",
        postfix = "\""
    )
}

fun String.deserializeListString(): List<String> {
    return removeSurrounding("\"")
        .split("\",\"")
        .map { it.trim() }
        .filter { it.isNotBlank() }
}

fun RecipeListDTO.toEntity(): RecipeListEntity {
    return RecipeListEntity(
        results = results.map { it.toEntity() },
        offset = offset,
        number = number,
        totalResults = totalResults
    )
}

fun RecipeDTO.toEntity(): RecipeEntity {
    return RecipeEntity(
        id = id,
        title = title,
        imageUrl = imageUrl,
        readyInMinutes = readyInMinutes,
        servings = servings,
        summary = summary,
        dishTypes = dishTypes,
        spoonacularScore = spoonacularScore,
    )
}

fun RecipeInfoDTO.toEntity(): RecipeInfoEntity {
    return RecipeInfoEntity(
        id = id,
        image = image,
        imageType = imageType,
        title = title,
        readyInMinutes = readyInMinutes,
        servings = servings,
        sourceUrl = sourceUrl,
        vegetarian = vegetarian,
        vegan = vegan,
        glutenFree = glutenFree,
        dairyFree = dairyFree,
        veryHealthy = veryHealthy,
        cheap = cheap,
        veryPopular = veryPopular,
        sustainable = sustainable,
        weightWatcherSmartPoints = weightWatcherSmartPoints,
        gaps = gaps,
        aggregateLikes = aggregateLikes,
        healthScore = healthScore,
        pricePerServing = pricePerServing,
        summary = summary,
        dishTypes = dishTypes,
        instructions = instructions,
        spoonacularScore = spoonacularScore
    )
}

fun RecipeDTO.toDbModel(): RecipeDbModel {
    return RecipeDbModel(
        id = id,
        title = title,
        imageUrl = imageUrl,
        readyInMinutes = readyInMinutes,
        servings = servings,
        summary = summary,
        dishTypes = dishTypes.serializeListString(),
        spoonacularScore = spoonacularScore
    )
}

fun RecipeDbModel.toEntity(): RecipeEntity {
    return RecipeEntity(
        id = id,
        title = title,
        imageUrl = imageUrl,
        readyInMinutes = readyInMinutes,
        servings = servings,
        summary = summary,
        dishTypes = dishTypes.deserializeListString(),
        spoonacularScore = spoonacularScore
    )
}

fun RecipeInfoDTO.toDbModel(): RecipeInfoDbModel {
    return RecipeInfoDbModel(
        id = id,
        image = image,
        imageType = imageType,
        title = title,
        readyInMinutes = readyInMinutes,
        servings = servings,
        sourceUrl = sourceUrl,
        vegetarian = vegetarian,
        vegan = vegan,
        glutenFree = glutenFree,
        dairyFree = dairyFree,
        veryHealthy = veryHealthy,
        cheap = cheap,
        veryPopular = veryPopular,
        sustainable = sustainable,
        weightWatcherSmartPoints = weightWatcherSmartPoints,
        gaps = gaps,
        aggregateLikes = aggregateLikes,
        healthScore = healthScore,
        pricePerServing = pricePerServing,
        summary = summary,
        dishTypes = dishTypes.serializeListString(),
        instructions = instructions,
        spoonacularScore = spoonacularScore
    )
}

fun RecipeInfoDbModel.toEntity(): RecipeInfoEntity {
    return RecipeInfoEntity(
        id = id,
        image = image,
        imageType = imageType,
        title = title,
        readyInMinutes = readyInMinutes,
        servings = servings,
        sourceUrl = sourceUrl,
        vegetarian = vegetarian,
        vegan = vegan,
        glutenFree = glutenFree,
        dairyFree = dairyFree,
        veryHealthy = veryHealthy,
        cheap = cheap,
        veryPopular = veryPopular,
        sustainable = sustainable,
        weightWatcherSmartPoints = weightWatcherSmartPoints,
        gaps = gaps,
        aggregateLikes = aggregateLikes,
        healthScore = healthScore,
        pricePerServing = pricePerServing,
        summary = summary,
        dishTypes = dishTypes.deserializeListString(),
        instructions = instructions,
        spoonacularScore = spoonacularScore
    )
}