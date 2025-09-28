package com.org.recipeapp.core.di.module

import android.content.Context
import com.org.data.di.module.ApiKey
import com.org.data.di.module.BaseUrl
import com.org.recipeapp.BuildConfig
import com.org.recipeapp.core.di.ApplicationContext
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
object AppModule {

    @Provides
    @Singleton
    @BaseUrl
    fun provideBaseUrl(): String = BuildConfig.API_URL

    @Provides
    @Singleton
    @ApiKey
    fun provideApiKey(): String = BuildConfig.API_KEY

    @Provides
    @Singleton
    @ApplicationContext
    fun provideContext(
        context: Context,
    ): Context {
        return context.applicationContext
    }


}