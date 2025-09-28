package com.org.domain.use_case

import com.org.domain.repository.ImageRepository
import kotlinx.coroutines.flow.Flow

class LoadImageUseCase(
    private val imageRepository: ImageRepository
) {

    operator fun invoke(url: String) : Flow<ByteArray> {
        return imageRepository.loadImage(url)
    }
}