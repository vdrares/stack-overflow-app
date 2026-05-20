package com.vdr.timestest.data.local

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserPreferencesDataSource @Inject constructor(
    @ApplicationContext context: Context
) {

    private companion object {
        const val PREFS_NAME = "user_preferences"
        const val KEY_FOLLOWING_USER_IDS = "following_user_ids"
    }

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    suspend fun getFollowingUserIds(): Set<Long> = withContext(Dispatchers.IO) {
        prefs.getStringSet(KEY_FOLLOWING_USER_IDS, emptySet()).orEmpty().mapNotNull { it.toLongOrNull() }.toSet()
    }

    suspend fun updateFollowingState(userId: Long, isFollowing: Boolean) = withContext(Dispatchers.IO) {
        val followingUserIds = prefs.getStringSet(KEY_FOLLOWING_USER_IDS, emptySet()).orEmpty().toMutableSet()
        val key = userId.toString()
        if (isFollowing) {
            followingUserIds.add(key)
        } else {
            followingUserIds.remove(key)
        }
        prefs.edit().putStringSet(KEY_FOLLOWING_USER_IDS, followingUserIds.map { it.toString() }.toSet()).apply()
    }
}