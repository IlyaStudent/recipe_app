package com.org.recipeapp.feature.recipe_list.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.org.domain.entity.RecipeListEntity
import com.org.domain.params.RecipesQueryParams
import com.org.domain.use_case.GetRecipeListUseCase
import com.org.recipeapp.core.util.ApiResponseState
import com.org.recipeapp.core.util.MealType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject

typealias RecipeListState = ApiResponseState<RecipeListEntity>

class RecipeListViewModel @Inject constructor(
    private val getRecipeListUseCase: GetRecipeListUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow<RecipeListState>(ApiResponseState.Initial)
    val state = _state.asStateFlow()

    private val _selectedMealTypeState = MutableStateFlow<MealType?>(null)
    val selectedMealTypeState = _selectedMealTypeState.asStateFlow()

    private val _searchQueryState = MutableStateFlow<String?>(null)
    val searchQueryState = _searchQueryState.asStateFlow()

    private var currentParams = RecipesQueryParams.DEFAULT

    init {
        loadRecipes()
    }

    fun processCommand(command: RecipeListViewModelCommand) {
        viewModelScope.launch {
            when (command) {
                RecipeListViewModelCommand.GetRecipes -> {
                    loadRecipes()
                }

                is RecipeListViewModelCommand.ChangeDishTypeFilter -> {
                    changeDishTypeFilter(command.mealType)
                }

                is RecipeListViewModelCommand.ChangeSearchQueryFilter -> {
                    changeSearchFilter(command.searchQuery)
                }

                is RecipeListViewModelCommand.SearchRecipes -> {
                    searchRecipes(command.searchQuery)
                }
            }
        }

    }

    private fun loadRecipes() {
        val hasReachEnd = _state.value.data?.hasReachEnd ?: false
        if (hasReachEnd || _state.value.isLoading) return

        val currentLoadedRecipesData = _state.value.data

        getRecipeListUseCase(currentParams)
            .onStart {
                _state.value = ApiResponseState.Loading(currentLoadedRecipesData)
            }
            .onEach { data ->
                val allRecipes = (currentLoadedRecipesData?.results ?: listOf()) + data.results
                val recipeListData = data.copy(
                    results = allRecipes
                )

                _state.value = ApiResponseState.Success(recipeListData)
            }
            .catch { error ->
                _state.value = ApiResponseState.Error(
                    data = currentLoadedRecipesData,
                    throwable = error
                )
            }
            .launchIn(viewModelScope)

        currentParams = getRecipeListUseCase.loadNextPage(currentParams)
    }

    private fun changeDishTypeFilter(
        mealType: MealType,
    ) {
        if (_selectedMealTypeState.value == mealType) {
            _selectedMealTypeState.value = null
        } else {
            _selectedMealTypeState.value = mealType
        }

        changeParams(mealType = _selectedMealTypeState.value?.value ?: "")
    }

    private fun changeSearchFilter(
        searchQuery: String,
    ) {
        _searchQueryState.value = searchQuery
    }

    private fun searchRecipes(
        searchQuery: String,
    ) {
        _searchQueryState.value = searchQuery

        changeParams(searchQuery = searchQuery)
    }

    private fun changeParams(
        mealType: String? = null,
        searchQuery: String? = null,
    ) {
        currentParams = RecipesQueryParams.DEFAULT.copy(
            searchQuery = searchQuery ?: currentParams.searchQuery,
            mealType = mealType ?: currentParams.mealType,
        )
        _state.value = ApiResponseState.Initial
        loadRecipes()
    }

}