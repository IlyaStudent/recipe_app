package com.org.recipeapp

import android.app.Application
import android.content.Context
import com.org.recipeapp.core.di.AppComponent
import com.org.recipeapp.core.di.DaggerAppComponent

class RecipeApplication : Application() {
    lateinit var appComponent: AppComponent

    override fun onCreate() {
        appComponent = DaggerAppComponent.factory().create(this)
        super.onCreate()
    }
}

val Context.appComponent: AppComponent
    get() = when (this) {
        is RecipeApplication -> appComponent
        else -> applicationContext.appComponent
    }