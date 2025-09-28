package com.org.recipeapp.core.di

import android.content.Context
import com.org.data.di.module.DataModule
import com.org.data.di.module.DatabaseModule
import com.org.data.di.module.NetworkModule
import com.org.recipeapp.core.di.module.AppModule
import com.org.recipeapp.core.di.module.DomainModule
import com.org.recipeapp.core.di.module.ViewModelModule
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        DataModule::class,
        NetworkModule::class,
        DatabaseModule::class,
        DomainModule::class,
        ViewModelModule::class,
        AppModule::class
    ]
)
interface AppComponent : InjectActivities {

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): AppComponent
    }

}