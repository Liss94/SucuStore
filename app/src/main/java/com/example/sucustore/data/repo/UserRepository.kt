package com.example.sucustore.data.repo

import com.example.sucustore.SucuStoreApp
import com.example.sucustore.data.db.entity.User

class UserRepository {

    private val userDao = SucuStoreApp.database.userDao()

    // Registrar usuario nuevo
    suspend fun registerUser(user: User): Long {
        return userDao.insert(user)
    }

    // Buscar usuario por correo
    suspend fun getUserByEmail(email: String): User? {
        return userDao.findByEmail(email)
    }
}