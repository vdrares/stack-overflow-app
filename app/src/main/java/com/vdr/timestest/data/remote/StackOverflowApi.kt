package com.vdr.timestest.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface StackOverflowApi {
    @GET("2.2/users")
    suspend fun getTopUsers(
        @Query("page") page: Int,
        @Query("pagesize") pageSize: Int,
        @Query("order") order: String,
        @Query("sort") sort: String,
        @Query("site") site: String,
    ) : UserResponseDto
}