package com.org.recipeapp.core.navigation

sealed class AppRoutes(val route: String) {

    object RecipeList : AppRoutes("recipes_list")

    object RecipeInfo : AppRoutes("recipe_info/{recipeId}") {
        fun createRoute(recipeId: Int) = "recipe_info/$recipeId"
    }

}