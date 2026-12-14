package com.example.demo.data.mapper

import com.example.demo.data.remote.dto.UserDto
import com.example.demo.domain.model.User

fun UserDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        email = email,
        phone = phone,
        profileUrl = "https://xsgames.co/randomusers/assets/avatars/female/$id.jpg",
        address = "${address.suite}, ${address.street}, ${address.city}"
    )
}