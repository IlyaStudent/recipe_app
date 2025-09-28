package com.org.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.org.data.local.db_model.RecipeInfoDbModel

@Dao
interface RecipeInfoDAO {
    @Query("SELECT * FROM recipe_info WHERE id = :id")
    suspend fun getRecipeInfoById(id: Int): RecipeInfoDbModel?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipeInfo(recipeInfo: RecipeInfoDbModel)

    @Query("DELETE FROM recipe_info WHERE id = :id")
    suspend fun deleteRecipeInfo(id: Int)

    @Query("SELECT COUNT(*) FROM recipe_info WHERE id = :id")
    suspend fun getRecipeInfoCount(id: Int): Int
}