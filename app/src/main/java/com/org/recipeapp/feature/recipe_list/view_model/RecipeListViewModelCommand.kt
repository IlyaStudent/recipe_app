package com.org.recipeapp.feature.recipe_list.view_model

import com.org.recipeapp.core.util.MealType

sealed interface RecipeListViewModelCommand {

    data object GetRecipes : RecipeListViewModelCommand

    data class ChangeDishTypeFilter(
        val mealType: MealType,
    ) : RecipeListViewModelCommand

    data class ChangeSearchQueryFilter(
        val searchQuery: String,
    ) : RecipeListViewModelCommand

    data class SearchRecipes(
        val searchQuery: String,
    ) : RecipeListViewModelCommand

}