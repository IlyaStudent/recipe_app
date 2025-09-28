package com.org.recipeapp.core.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.ImageBitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.org.recipeapp.core.di.module.LocalViewModelProvider

@Composable
fun rememberImageBitmapFromBytes(data: ByteArray?): ImageBitmap? {
    return remember(data) {
        data?.toImageBitmap()
    }
}

@Composable
inline fun <reified T : ViewModel> viewModel(): T {
    val factory = LocalViewModelProvider.current
    return viewModel(factory = factory)
}