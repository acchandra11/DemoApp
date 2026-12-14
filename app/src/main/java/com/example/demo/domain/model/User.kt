package com.example.demo.domain.model

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String,
    val profileUrl: String?,
    val address: String
)