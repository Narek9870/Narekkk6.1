package com.example.narekkk.data

import retrofit2.http.GET

interface PicsumApi {
    @GET("products")
    suspend fun getPhotos(): ProductResponse // Теперь получаем ProductResponse
}