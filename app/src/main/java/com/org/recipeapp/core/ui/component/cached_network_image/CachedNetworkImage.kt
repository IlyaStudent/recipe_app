package com.org.recipeapp.core.ui.component.cached_network_image

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.org.recipeapp.R
import com.org.recipeapp.core.di.module.LocalViewModelProvider
import com.org.recipeapp.core.ui.component.cached_network_image.view_model.CachedNetworkImageViewModel
import com.org.recipeapp.core.util.StateContent
import com.org.recipeapp.core.util.rememberImageBitmapFromBytes

@Composable
fun CachedNetworkImage(
    modifier: Modifier = Modifier,
    imageUrl: String,
    contentDescription: String? = null,
) {
    val viewModel: CachedNetworkImageViewModel = viewModel(
        factory = LocalViewModelProvider.current,
        key = imageUrl,
    )
    val state by viewModel.state.collectAsState()

    LaunchedEffect(imageUrl) {
        viewModel.loadImage(imageUrl)
    }

    state.StateContent(
        onInitial = {
            ImagePlaceholder(modifier)
        },
        onLoading = {
            LoadingImage(modifier)
        },
        onSuccess = { data ->
            ImageFromBytes(
                data = data, modifier = modifier,
                contentDescription = contentDescription
            )
        },
        onError = { error ->
            ErrorImage(
                modifier = modifier,
                onRetry = { viewModel.loadImage(imageUrl) }
            )
        }
    )
}

@Composable
private fun ImagePlaceholder(
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .background(color = Color.LightGray)
    )
}

@Composable
private fun LoadingImage(
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
        ImagePlaceholder(modifier = Modifier.matchParentSize())
    }
}

@Composable
private fun ErrorImage(
    modifier: Modifier = Modifier,
    onRetry: () -> Unit,
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = stringResource(R.string.error),
                tint = Color.Red
            )
            Text(
                text = stringResource(R.string.failed_to_load_image),
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
            Button(onClick = onRetry) {
                Text(stringResource(R.string.retry))
            }
        }
        ImagePlaceholder(modifier = Modifier.matchParentSize())
    }
}

@Composable
private fun ImageFromBytes(
    modifier: Modifier = Modifier,
    data: ByteArray,
    contentDescription: String? = null,
    contentScale: ContentScale = ContentScale.Crop,
) {
    val imageBitmap = rememberImageBitmapFromBytes(data)

    imageBitmap?.let { bitmap ->
        Image(
            bitmap = bitmap,
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = contentScale
        )
    }
}


