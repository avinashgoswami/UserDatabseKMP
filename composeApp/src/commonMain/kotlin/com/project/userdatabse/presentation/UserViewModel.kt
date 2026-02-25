package com.project.userdatabse.presentation

import com.project.userdatabse.data.UserRepository
import com.project.userdatabse.domain.User
import kotlinx.coroutines.flow.StateFlow

class UserViewModel {

    private val repository = UserRepository()

    val users: StateFlow<List<User>> = repository.users

    fun saveUser(name: String, email: String, age: Int) {
        repository.saveUser(name, email, age)
    }
}