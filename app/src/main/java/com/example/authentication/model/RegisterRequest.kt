package com.example.authentication.model

data class RegisterRequest(
    val fullName: String,
    val username: String,
    val phone: String,
    val email: String,
    val password: String
)