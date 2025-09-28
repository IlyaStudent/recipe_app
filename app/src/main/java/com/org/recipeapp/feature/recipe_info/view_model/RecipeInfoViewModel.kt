package com.org.recipeapp.feature.recipe_info.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.org.domain.entity.RecipeInfoEntity
import com.org.domain.use_case.GetRecipeInfoUseCase
import com.org.recipeapp.core.util.ApiResponseState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

typealias RecipeInfoState = ApiResponseState<RecipeInfoEntity>

class RecipeInfoViewModel @Inject constructor(
    private val getRecipeInfoUseCase: GetRecipeInfoUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow<RecipeInfoState>(ApiResponseState.Initial)
    val state = _state.asStateFlow()

    fun getRecipeInfo(id: Int) {
        getRecipeInfoUseCase(id)
            .onStart {
                _state.value = ApiResponseState.Initial
            }
            .onEach { data ->
                _state.value = ApiResponseState.Success(data)
            }
            .catch { throwable ->
                _state.value = ApiResponseState.Error(throwable)
            }
            .launchIn(viewModelScope)
    }

}