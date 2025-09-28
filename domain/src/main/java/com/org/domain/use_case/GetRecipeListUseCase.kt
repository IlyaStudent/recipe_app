package com.org.domain.use_case

import com.org.domain.entity.RecipeListEntity
import com.org.domain.params.RecipesQueryParams
import com.org.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow

class GetRecipeListUseCase(
    private val recipeRepository: RecipeRepository,
) {
    operator fun invoke(params: RecipesQueryParams): Flow<RecipeListEntity> {
        return recipeRepository.getRecipeList(params)
    }

    fun loadNextPage(currentParams: RecipesQueryParams): RecipesQueryParams {
        val newOffset = currentParams.offset + currentParams.number

        return if (currentParams.offset >= RecipesQueryParams.MAX_OFFSET) {
            currentParams
        } else {
            currentParams.copy(offset = newOffset)
        }
    }

}