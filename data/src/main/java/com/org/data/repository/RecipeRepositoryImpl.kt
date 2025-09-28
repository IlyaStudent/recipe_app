package com.org.data.repository

import com.org.data.local.dao.RecipeDAO
import com.org.data.local.dao.RecipeInfoDAO
import com.org.data.mapper.toDbModel
import com.org.data.mapper.toEntity
import com.org.data.remote.service.RecipeApiService
import com.org.domain.entity.RecipeInfoEntity
import com.org.domain.entity.RecipeListEntity
import com.org.domain.params.RecipesQueryParams
import com.org.domain.repository.RecipeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RecipeRepositoryImpl @Inject constructor(
    private val recipeApiService: RecipeApiService,
    private val recipeDAO: RecipeDAO,
    private val recipeInfoDAO: RecipeInfoDAO,
) : RecipeRepository {

    override fun getRecipeList(params: RecipesQueryParams): Flow<RecipeListEntity> {
        return flow {
            try {
                val remoteData = recipeApiService.getRecipeList(
                    query = params.searchQuery,
                    mealType = params.mealType,
                    offset = params.offset,
                    number = params.number,
                )
                val recipeDbModels = remoteData.results.map { it.toDbModel() }
                recipeDAO.insertRecipes(recipeDbModels)

                emit(remoteData.toEntity())
            } catch (_: Exception) {
                val localData = recipeDAO.getRecipeList(
                    searchQuery = params.searchQuery,
                    mealType = params.mealType
                )

                localData.map { recipes ->
                    val results = recipes.map { it.toEntity() }
                    RecipeListEntity(
                        results = results,
                        offset = 0,
                        number = results.size,
                        totalResults = results.size
                    )
                }.collect { emit(it) }
            }

        }.flowOn(Dispatchers.IO)
    }

    override fun getRecipeInfo(id: Int): Flow<RecipeInfoEntity> {
        return flow {
            try {
                val remoteData = recipeApiService.getRecipeInfo(id)
                val recipeInfoDbModel = remoteData.toDbModel()
                recipeInfoDAO.insertRecipeInfo(recipeInfoDbModel)

                emit(remoteData.toEntity())
            } catch (_: Exception) {
                val isLocalDataExists = recipeInfoDAO.getRecipeInfoCount(id) >= 1
                if (!isLocalDataExists) {
                    throw Exception("No local data about this recipe")
                }

                val localData = recipeInfoDAO.getRecipeInfoById(id)
                val recipeInfoEntity = localData!!.toEntity()
                emit(recipeInfoEntity)
            }

        }.flowOn(Dispatchers.IO)
    }

}