package com.vdr.timestest

import com.vdr.timestest.domain.model.User
import com.vdr.timestest.domain.usecase.GetUsersUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class GetUsersUseCaseTest {
    @Test
    fun `test usecase returns the repository result`() = runBlocking {
        val users = listOf(
            User(1L, "Alice", 100L, null),
            User(2L, "Bob", 200L, "https://example.com/b.png")
        )
        val fakeRepo = FakeUserRepository().apply {
            getTopUsersResult = Result.success(users)
        }
        val useCase = GetUsersUseCase(fakeRepo)
        val result = useCase()
        assertEquals(Result.success(users), result)
    }

    @Test
    fun `test usecase propagates failure from repository`() = runBlocking {
        val failure = Result.failure<List<User>>(RuntimeException("boom"))
        val fakeRepo = FakeUserRepository().apply {
            getTopUsersResult = failure
        }
        val useCase = GetUsersUseCase(fakeRepo)
        val result = useCase()
        assertEquals(failure, result)
    }
}