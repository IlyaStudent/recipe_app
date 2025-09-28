package com.org.recipeapp.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.org.recipeapp.feature.recipe_info.RecipeInfoScreen
import com.org.recipeapp.feature.recipe_list.RecipeListScreen

@Composable
fun AppNavigation(
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.RecipeList.route
    ) {
        // RecipeList
        composable(AppRoutes.RecipeList.route) {
            RecipeListScreen(
                navController = navController,
            )
        }

        // RecipeInfo
        composable(
            AppRoutes.RecipeInfo.route,
            arguments = listOf(
                navArgument("recipeId")
                { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: 0
            RecipeInfoScreen(
                recipeId = recipeId,
                navController = navController,
            )
        }
    }
}