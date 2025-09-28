package com.org.recipeapp.feature.recipe_list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.org.recipeapp.core.di.module.LocalViewModelProvider
import com.org.recipeapp.core.navigation.AppRoutes
import com.org.recipeapp.core.ui.component.error_component.ErrorComponent
import com.org.recipeapp.core.ui.component.loading_component.LoadingComponent
import com.org.recipeapp.core.ui.component.top_bar_component.TopBarComponent
import com.org.recipeapp.feature.recipe_list.component.MealTypeFilterComponent
import com.org.recipeapp.feature.recipe_list.component.RecipeListComponent
import com.org.recipeapp.feature.recipe_list.component.RecipeListSearchBar
import com.org.recipeapp.feature.recipe_list.view_model.RecipeListViewModel
import com.org.recipeapp.feature.recipe_list.view_model.RecipeListViewModelCommand

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeListScreen(
    navController: NavController,
) {
    val viewModel: RecipeListViewModel = viewModel(
        factory = LocalViewModelProvider.current
    )

    val state by viewModel.state.collectAsState()
    val selectedMealType by viewModel.selectedMealTypeState.collectAsState()
    val searchQuery by viewModel.searchQueryState.collectAsState()

    Scaffold(
        topBar = {
            TopBarComponent("Recipes", navController)
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column {
                RecipeListSearchBar(
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    searchQuery = searchQuery ?: "",
                    onQueryChange = {
                        viewModel.processCommand(
                            RecipeListViewModelCommand.ChangeSearchQueryFilter(
                                it
                            )
                        )
                    },
                    onSearch = {
                        viewModel.processCommand(
                            RecipeListViewModelCommand.SearchRecipes(
                                it
                            )
                        )
                    }
                )

                MealTypeFilterComponent(
                    selectedMealType = selectedMealType,
                    onMealTypeSelected = {
                        viewModel.processCommand(
                            RecipeListViewModelCommand.ChangeDishTypeFilter(
                                it
                            )
                        )
                    }
                )
                when {
                    state.isInitial -> {}
                    // First loading
                    !state.hasData && state.isLoading -> {
                        LoadingComponent()
                    }
                    // Error with no data
                    !state.hasData && state.isError -> {
                        ErrorComponent()
                    }

                    else -> {

                        RecipeListComponent(
                            modifier = Modifier
                                .fillMaxSize(),
                            recipeList = state.data?.results ?: listOf(),
                            loadMoreRecipes = {
                                viewModel.processCommand(RecipeListViewModelCommand.GetRecipes)
                            }, onRecipeClick = { id ->
                                navController.navigate(
                                    AppRoutes.RecipeInfo.createRoute(id)
                                )
                            }
                        )
                    }

                }
            }

            if (state.isLoading && state.data != null) {
                LoadingComponent()
            }
        }
    }
}