package com.org.recipeapp.feature.recipe_info

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.org.recipeapp.core.di.module.LocalViewModelProvider
import com.org.recipeapp.core.ui.component.error_component.ErrorComponent
import com.org.recipeapp.core.ui.component.loading_component.LoadingComponent
import com.org.recipeapp.core.ui.component.top_bar_component.TopBarComponent
import com.org.recipeapp.core.util.StateContent
import com.org.recipeapp.feature.recipe_info.component.RecipeInfoComponent
import com.org.recipeapp.feature.recipe_info.view_model.RecipeInfoViewModel

@Composable
fun RecipeInfoScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    recipeId: Int,
) {
    val viewModel: RecipeInfoViewModel = viewModel(factory = LocalViewModelProvider.current)
    val state by viewModel.state.collectAsState()

    LaunchedEffect(recipeId) {
        viewModel.getRecipeInfo(recipeId)
    }

    Scaffold(
        topBar = {
            TopBarComponent(
                title = state.data?.title ?: "",
                navController = navController
            )
        }
    ) { paddingValues ->
        state.StateContent(
            onInitial = {
            },
            onLoading = {
                LoadingComponent()
            },
            onSuccess = { recipe ->
                RecipeInfoComponent(
                    modifier = Modifier.padding(paddingValues),
                    recipe = recipe,
                )
            },
            onError = { error ->
                ErrorComponent(
                    modifier = modifier,
                    error = error
                )
            }
        )
    }

}