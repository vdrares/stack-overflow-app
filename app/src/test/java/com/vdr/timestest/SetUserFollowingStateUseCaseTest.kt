package com.vdr.timestest

import com.vdr.timestest.domain.usecase.SetUserFollowingStateUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class SetUserFollowingStateUseCaseTest {
    @Test
    fun `test use case delegates follow update to repository`() = runBlocking {
        val fakeRepo = FakeUserRepository()
        val useCase = SetUserFollowingStateUseCase(fakeRepo)

        useCase(userId = 42L, isFollowing = true)

        assertEquals(listOf(42L to true), fakeRepo.followingUpdates)
    }

    @Test
    fun `test use case delegates unfollow update to repository`() = runBlocking {
        val fakeRepo = FakeUserRepository()
        val useCase = SetUserFollowingStateUseCase(fakeRepo)

        useCase(userId = 42L, isFollowing = false)

        assertEquals(listOf(42L to false), fakeRepo.followingUpdates)
    }
}