package com.vdr.timestest.domain.usecase

import com.vdr.timestest.data.repository.UserRepository
import javax.inject.Inject

class SetUserFollowStateUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(userId: Long, isFollowing: Boolean) {
        userRepository.updateFollowingState(userId, isFollowing)
    }
}