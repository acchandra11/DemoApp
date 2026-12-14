package com.example.demo.data.remote.dto

data class UserDto(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String,
    val address: AddressDto
)

data class AddressDto(
    val street: String,
    val suite: String,
    val city: String,
    val zipcode: String,
    val geo: GeoDto
)

data class GeoDto(
    val lat: String,
    val lng: String
)