package com.example.narekkk.domain

interface PhotoRepository {
    suspend fun getPhotos(): Result<List<Photo>>
}