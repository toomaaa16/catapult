package com.example.catapult.data.repository


import com.example.catapult.data.remote.api.LeaderboardApi
import com.example.catapult.data.remote.dto.QuizResultDto
import javax.inject.Inject

class LeaderboardRepository @Inject constructor(
    private val leaderboardApi: LeaderboardApi
) {

    suspend fun getLeaderboard(category: Int = 1): List<QuizResultDto> {
        return leaderboardApi.getLeaderboard(category)
    }

}
