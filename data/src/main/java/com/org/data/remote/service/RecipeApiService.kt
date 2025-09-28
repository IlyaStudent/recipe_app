package com.org.data.remote.service

import com.org.data.remote.ApiEndpoints
import com.org.data.remote.dto.RecipeInfoDTO
import com.org.data.remote.dto.RecipeListDTO
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RecipeApiService {

    @GET(ApiEndpoints.RECIPES_COMPLEX_SEARCH)
    suspend fun getRecipeList(
        @Query("query") query: String,
        @Query("type") mealType: String,
        @Query("offset") offset: Int,
        @Query("number") number: Int,
        @Query("addRecipeInformation") addRecipeInformation: Boolean = true,
    ): RecipeListDTO

    @GET(ApiEndpoints.RECIPE_INFO)
    suspend fun getRecipeInfo(
        @Path("id") id: Int,
    ): RecipeInfoDTO
}