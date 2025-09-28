package com.org.data.di.module

import com.org.data.repository.ImageRepositoryImpl
import com.org.data.repository.RecipeRepositoryImpl
import com.org.domain.repository.ImageRepository
import com.org.domain.repository.RecipeRepository
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
interface DataModule {

    @Binds
    @Singleton
    fun bindRecipeRepository(
        impl: RecipeRepositoryImpl,
    ): RecipeRepository

    @Binds
    @Singleton
    fun bindImageRepository(
        impl: ImageRepositoryImpl,
    ): ImageRepository

}