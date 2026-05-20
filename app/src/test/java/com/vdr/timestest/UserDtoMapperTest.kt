package com.vdr.timestest

import com.vdr.timestest.data.remote.UserDto
import com.vdr.timestest.data.remote.toDomain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class UserDtoMapperTest {

    @Test
    fun `maps all fields from DTO to domain User`() {
        val dto = UserDto(
            userId = 1,
            displayName = "Jon",
            reputation = 10L,
            profileImage = "https://example.com/avatar.png"
        )

        val user = dto.toDomain()

        assertEquals(1, user.id)
        assertEquals("Jon", user.displayName)
        assertEquals(10, user.reputation)
        assertEquals("https://example.com/avatar.png", user.profileImageUrl)
    }

    @Test
    fun `defaults isFollowing to false`() {
        val dto = UserDto(
            userId = 1,
            displayName = "Anyone",
            reputation = 100L,
            profileImage = null
        )

        val user = dto.toDomain()

        assertFalse(user.isFollowing)
    }

}