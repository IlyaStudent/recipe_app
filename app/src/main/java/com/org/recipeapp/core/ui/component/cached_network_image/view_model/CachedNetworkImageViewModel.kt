package com.org.recipeapp.core.ui.component.cached_network_image.view_model

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.org.domain.use_case.LoadImageUseCase
import com.org.recipeapp.core.util.ApiResponseState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

typealias CachedNetworkImageState = ApiResponseState<ByteArray>

class CachedNetworkImageViewModel @Inject constructor(
    private val loadImageUseCase: LoadImageUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow<CachedNetworkImageState>(ApiResponseState.Initial)
    val state = _state.asStateFlow()

    fun loadImage(url: String) {
        Log.d("CachedImage",  "Load")
        loadImageUseCase(url)
            .onStart {
                _state.value = ApiResponseState.Loading()
            }
            .onEach { data ->
                Log.d("CachedImage",  "Success $data")
                _state.value = ApiResponseState.Success(data)
            }
            .catch { throwable ->
                Log.d("CachedImage",  "Error $throwable")
                _state.value = ApiResponseState.Error(throwable)
            }
            .launchIn(viewModelScope)
    }

}