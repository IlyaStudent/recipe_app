package com.org.domain.use_case

import com.org.domain.entity.RecipeInfoEntity
import com.org.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow

class GetRecipeInfoUseCase(
    private val recipeRepository: RecipeRepository,
) {
    operator fun invoke(id: Int): Flow<RecipeInfoEntity> {
        return recipeRepository.getRecipeInfo(id)
    }

}