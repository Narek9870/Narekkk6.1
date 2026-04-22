package com.example.narekkk.presentation

import com.example.narekkk.domain.Photo

sealed class PhotosState {
    object Loading : PhotosState()
    data class Success(val photos: List<Photo>) : PhotosState()
    data class Error(val message: String) : PhotosState()
}