package com.org.data.remote.service

import okhttp3.ResponseBody
import retrofit2.http.GET
import retrofit2.http.Url

interface ImageApiService {

    @GET
    suspend fun downloadImage(@Url url: String): ResponseBody

}