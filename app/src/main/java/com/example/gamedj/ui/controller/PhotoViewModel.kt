package com.example.gamedj.ui.controller

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PhotoViewModel : ViewModel() {

    private val _photos = MutableStateFlow<List<Bitmap>>(emptyList())
    val photos: StateFlow<List<Bitmap>> = _photos.asStateFlow()

    fun addPhoto(bitmap: Bitmap) {
        _photos.value = _photos.value + bitmap
    }

    fun clear() {
        _photos.value = emptyList()
    }
}


