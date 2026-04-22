package com.example.narekkk.di

import com.example.narekkk.data.NetworkModule
import com.example.narekkk.data.PhotoRepositoryImpl
import com.example.narekkk.domain.GetPhotosUseCase
import com.example.narekkk.presentation.PhotosViewModelFactory

object AppModule {
    // Централизованное место для создания всех "связей"
    private val api = NetworkModule.api
    private val repository = PhotoRepositoryImpl(api)
    val getPhotosUseCase = GetPhotosUseCase(repository)

    val viewModelFactory = PhotosViewModelFactory(getPhotosUseCase)
}