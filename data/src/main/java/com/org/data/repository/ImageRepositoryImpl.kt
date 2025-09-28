package com.org.data.repository

import com.org.data.local.dao.ImageDAO
import com.org.data.local.db_model.ImageDbModel
import com.org.data.remote.service.ImageApiService
import com.org.domain.repository.ImageRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class ImageRepositoryImpl @Inject constructor(
    private val imageApiService: ImageApiService,
    private val imageDAO: ImageDAO,
) : ImageRepository {
    override fun loadImage(url: String): Flow<ByteArray> {
        return flow {
            val localData = imageDAO.getImageByUrl(url)
            if (localData != null) {
                emit(localData.data)
                return@flow
            }

            val remoteResponse = imageApiService.downloadImage(url)
            val imageData = remoteResponse.bytes()
            val imageDbModel = ImageDbModel(
                url = url,
                data = imageData
            )
            imageDAO.insertImage(imageDbModel)
            emit(imageData)

        }.flowOn(Dispatchers.IO)
    }
}