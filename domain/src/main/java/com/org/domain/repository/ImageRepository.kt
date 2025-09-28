package com.org.domain.repository

import kotlinx.coroutines.flow.Flow

interface ImageRepository {

    fun loadImage(url: String) : Flow<ByteArray>

}