package com.vdr.timestest.domain.usecase

import com.vdr.timestest.data.repository.UserRepository
import com.vdr.timestest.domain.model.User
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(): Result<List<User>> = userRepository.getTopUsers()
}