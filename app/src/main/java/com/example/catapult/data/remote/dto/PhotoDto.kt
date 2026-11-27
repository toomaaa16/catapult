package com.example.catapult.data.remote.dto


import android.annotation.SuppressLint
import kotlinx.serialization.Serializable

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class PhotoDto(
    val id: String,
    val url: String,
    val breeds: List<BreedDto> = emptyList()
)
