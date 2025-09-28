package com.org.recipeapp.core.di.module

import com.org.domain.repository.ImageRepository
import com.org.domain.repository.RecipeRepository
import com.org.domain.use_case.LoadImageUseCase
import com.org.domain.use_case.GetRecipeInfoUseCase
import com.org.domain.use_case.GetRecipeListUseCase
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
object DomainModule {

    @Provides
    @Singleton
    fun provideLoadImageUseCase(
        imageRepository: ImageRepository,
    ): LoadImageUseCase {
        return LoadImageUseCase(imageRepository)
    }

    @Provides
    @Singleton
    fun provideGetRecipeInfoUseCase(
        recipeRepository: RecipeRepository,
    ): GetRecipeInfoUseCase {
        return GetRecipeInfoUseCase(recipeRepository)
    }

    @Provides
    @Singleton
    fun provideGetRecipeListUseCase(
        recipeRepository: RecipeRepository,
    ): GetRecipeListUseCase {
        return GetRecipeListUseCase(recipeRepository)
    }

}