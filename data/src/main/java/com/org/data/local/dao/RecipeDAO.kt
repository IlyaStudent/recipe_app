package com.org.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.org.data.local.db_model.RecipeDbModel
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDAO {

    @Query(
        """
        SELECT * FROM recipes
        WHERE (:searchQuery = '' OR title LIKE '%' || :searchQuery || '%')
        AND (:mealType = '' OR dishTypes LIKE '%' || :mealType || '%')
    """
    )
    fun getRecipeList(searchQuery: String, mealType: String): Flow<List<RecipeDbModel>>

    @Query("SELECT COUNT(*) FROM recipes")
    suspend fun getRecipesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipes(recipes: List<RecipeDbModel>)
}