package com.org.recipeapp.core.di.module

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.lifecycle.ViewModelProvider

val LocalViewModelProvider = staticCompositionLocalOf<ViewModelProvider.Factory> {
    error("ViewModelProvider not provided")
}