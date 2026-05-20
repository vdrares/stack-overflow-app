package com.vdr.timestest.data.remote

import com.vdr.timestest.domain.model.User
import javax.inject.Inject

class UserRemoteDataSource @Inject constructor(
    private val api: StackOverflowApi
) {
    suspend fun fetchTopUsers(): List<User> = api.getTopUsers(
        page = 1,
        pageSize = 20,
        order = "desc",
        sort = "reputation",
        site = "stackoverflow"
    ).items.map { it.toDomain() }
}