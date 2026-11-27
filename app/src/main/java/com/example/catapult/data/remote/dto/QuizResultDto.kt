package com.example.catapult.data.remote.dto

import android.annotation.SuppressLint
import kotlinx.serialization.Serializable

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class QuizResultDto(
    val nickname: String,
    val result: Double,
    val category: Int,
    val createdAt: Long
)
