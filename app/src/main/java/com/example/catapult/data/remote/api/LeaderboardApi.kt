package com.example.catapult.data.remote.api


import com.example.catapult.data.remote.dto.QuizResultDto
import retrofit2.http.GET
import retrofit2.http.Query

interface LeaderboardApi {

    @GET("leaderboard")
    suspend fun getLeaderboard(
        @Query("category") category: Int = 1
    ): List<QuizResultDto>

}
