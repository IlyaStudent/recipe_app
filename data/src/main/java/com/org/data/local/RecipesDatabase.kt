package com.org.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.org.data.local.dao.ImageDAO
import com.org.data.local.dao.RecipeDAO
import com.org.data.local.dao.RecipeInfoDAO
import com.org.data.local.db_model.ImageDbModel
import com.org.data.local.db_model.RecipeDbModel
import com.org.data.local.db_model.RecipeInfoDbModel

@Database(
    entities = [
        RecipeDbModel::class,
        RecipeInfoDbModel::class,
        ImageDbModel::class,
    ],
    version = 2,
    exportSchema = false
)
abstract class RecipesDatabase : RoomDatabase() {

    abstract fun recipeDAO(): RecipeDAO

    abstract fun recipeInfoDAO(): RecipeInfoDAO

    abstract fun imageDAO(): ImageDAO
}