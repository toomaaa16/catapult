package com.example.catapult.data.remote.dto

import android.annotation.SuppressLint
import kotlinx.serialization.Serializable

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class WeightDto(
    val imperial: String,
    val metric: String
)
