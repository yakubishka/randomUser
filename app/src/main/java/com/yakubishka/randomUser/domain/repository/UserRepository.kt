package com.yakubishka.randomUser.domain.repository

import com.yakubishka.randomUser.data.model.UserDto
import com.yakubishka.randomUser.data.network.UserNetworkApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class UserRepository @Inject constructor(private val api: UserNetworkApi) {

    private var cache: List<UserDto> = emptyList()
    private var filteredCache: List<UserDto> = emptyList()

    private val _selectedUser = MutableStateFlow<UserDto?>(null)
    val selectedUser = _selectedUser.asStateFlow()

    suspend fun getUsers(force: Boolean, search: String = "") = withContext(Dispatchers.Default) {
        if (force || cache.isEmpty()) {
            cache = api.getUsers().result
        } else {
            delay(1000L)
        }
        val convertedSearch = search.replace("[\\p{P}\\s]+".toRegex(), "")
        filteredCache = cache.filter { user ->
            "${user.name.first}${user.name.last}".contains(
                other = convertedSearch,
                ignoreCase = true
            ) ||
                    "${user.name.last}${user.name.first}".contains(
                        other = convertedSearch,
                        ignoreCase = true
                    )
        }
        return@withContext filteredCache
    }

    fun setSelectedUser(index: Int) {
        _selectedUser.update { filteredCache[index] }
    }
}