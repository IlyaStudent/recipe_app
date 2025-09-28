package com.org.data.di.module

import android.content.Context
import androidx.room.Room
import com.org.data.local.RecipesDatabase
import com.org.data.local.dao.ImageDAO
import com.org.data.local.dao.RecipeDAO
import com.org.data.local.dao.RecipeInfoDAO
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class DatabaseModule {

    @Provides
    @Singleton
    fun provideRecipeDatabase(
        context: Context,
    ): RecipesDatabase {
        return Room.databaseBuilder<RecipesDatabase>(
            context = context,
            name = "recipes.db"
        )
            .fallbackToDestructiveMigration(true)
            .build()
    }

    @Provides
    @Singleton
    fun provideRecipeDAO(
        database: RecipesDatabase,
    ): RecipeDAO = database.recipeDAO()

    @Provides
    @Singleton
    fun provideRecipeInfoDAO(
        database: RecipesDatabase,
    ): RecipeInfoDAO = database.recipeInfoDAO()

    @Provides
    @Singleton
    fun provideImageDAO(
        database: RecipesDatabase,
    ): ImageDAO = database.imageDAO()
}