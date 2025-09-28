package com.org.domain.repository

import com.org.domain.entity.RecipeInfoEntity
import com.org.domain.entity.RecipeListEntity
import com.org.domain.params.RecipesQueryParams
import kotlinx.coroutines.flow.Flow

interface RecipeRepository {

    fun getRecipeList(params: RecipesQueryParams): Flow<RecipeListEntity>

    fun getRecipeInfo(id: Int): Flow<RecipeInfoEntity>

}