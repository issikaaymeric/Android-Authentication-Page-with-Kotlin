package com.example.authentication.model

data class AuthResponse(
    val token: String,
    val message: String?,
    val user: UserData?
)

data class UserData(
    val id: String,
    val fullName: String,
    val email: String
)