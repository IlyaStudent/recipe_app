package com.org.recipeapp.core.di.module

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.org.recipeapp.core.ui.component.cached_network_image.view_model.CachedNetworkImageViewModel
import com.org.recipeapp.feature.recipe_info.view_model.RecipeInfoViewModel
import com.org.recipeapp.feature.recipe_list.view_model.RecipeListViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface ViewModelModule {

    @Binds
    abstract fun bindViewModelFactory(
        factory: ViewModelFactory,
    ): ViewModelProvider.Factory

    @Binds
    @IntoMap
    @ViewModelKey(CachedNetworkImageViewModel::class)
    abstract fun bindCachedNetworkImageViewModel(
        cachedNetworkImageViewModel: CachedNetworkImageViewModel,
    ): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(RecipeInfoViewModel::class)
    abstract fun bindsRecipeInfoViewModel(
        recipeInfoViewModel: RecipeInfoViewModel,
    ): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(RecipeListViewModel::class)
    abstract fun bindRecipeListViewModel(
        recipeListViewModel: RecipeListViewModel,
    ): ViewModel
}