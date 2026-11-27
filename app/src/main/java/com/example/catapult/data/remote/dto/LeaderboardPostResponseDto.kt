package com.example.catapult.data.remote.dto


import android.annotation.SuppressLint
import kotlinx.serialization.Serializable

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class LeaderboardPostResponseDto(
    val result: QuizResultDto,
    val ranking: Int
)
