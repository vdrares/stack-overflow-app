package com.vdr.timestest.presentation.users

import android.net.http.HttpException
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vdr.timestest.domain.usecase.GetUsersUseCase
import com.vdr.timestest.domain.usecase.SetUserFollowingStateUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class UsersViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase,
    private val setUserFollowingStateUseCase: SetUserFollowingStateUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UsersUiState>(UsersUiState.Loading)
    val uiState: StateFlow<UsersUiState> = _uiState.asStateFlow()

    init {
        loadUsers()
    }

    fun onFollowToggle(userId: Long) {
        viewModelScope.launch {
            val currentState = _uiState.value as? UsersUiState.Success ?: return@launch
            val user = currentState.users.find { it.id == userId } ?: return@launch
            val newFollowing = !user.isFollowing

            _uiState.update { state ->
                if (state is UsersUiState.Success) {
                    state.copy(
                        users = state.users.map {
                            if (it.id == userId) it.copy(isFollowing = newFollowing) else it
                        }
                    )
                } else state
            }
            setUserFollowingStateUseCase(userId, newFollowing)
        }
    }

    fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = UsersUiState.Loading
            getUsersUseCase()
                .onSuccess { users -> _uiState.value = UsersUiState.Success(users) }
                .onFailure { error -> _uiState.value = UsersUiState.Error(getErrorMessage(error)) }
        }
    }

    private fun getErrorMessage(throwable: Throwable): String = when (throwable) {
        is UnknownHostException -> "No internet connection"
        is HttpException -> "Server error. Try again later."
        is IOException -> "Network problem. Check your connection."
        else -> "Couldn't load users."
    }
}