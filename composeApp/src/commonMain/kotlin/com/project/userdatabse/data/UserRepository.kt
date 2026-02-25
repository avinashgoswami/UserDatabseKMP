package com.project.userdatabse.data

import com.project.userdatabse.domain.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlin.random.Random

class UserRepository {

    private val userList = mutableListOf<User>()

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users

    fun saveUser(name: String, email: String, age: Int) {
        val user = User(
            id = Random.nextLong(),
            name = name,
            email = email,
            age = age
        )
        userList.add(user)
        _users.value = userList.toList()
    }
}