package com.vdr.timestest.domain.usecase

import com.vdr.timestest.data.repository.UserRepository
import com.vdr.timestest.domain.model.User
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetUsersUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(): Flow<Result<List<User>>> = userRepository.getTopUsers()
}