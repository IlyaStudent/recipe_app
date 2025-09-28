package com.org.recipeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.org.recipeapp.core.navigation.AppNavigation
import com.org.recipeapp.ui.theme.RecipeAppTheme
import javax.inject.Inject

class MainActivity : ComponentActivity() {
    @Inject
    lateinit var viewModelFactory: ViewModelProvider.Factory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RecipeAppTheme(viewModelFactory = viewModelFactory) {
                AppNavigation()
            }
        }

        appComponent.inject(this)
    }
}
