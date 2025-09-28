package com.org.domain.entity

import com.org.domain.params.RecipesQueryParams

data class RecipeListEntity(
    val results: List<RecipeEntity>,
    val offset: Int,
    val number: Int,
    val totalResults: Int,
) {
    val hasReachEnd: Boolean
        get() = offset >= RecipesQueryParams.MAX_OFFSET ||
                (offset + number) >= totalResults
}
