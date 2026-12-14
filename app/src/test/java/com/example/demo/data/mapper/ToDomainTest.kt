package com.example.demo.data.mapper

import com.example.demo.data.remote.dto.AddressDto
import com.example.demo.data.remote.dto.GeoDto
import com.example.demo.data.remote.dto.UserDto
import com.example.demo.domain.model.User
import org.junit.Assert.*
import org.junit.Test


class UserMapperTest {

    @Test
    fun `toDomain should map user id correctly`() {
        // Arrange
        val userDto = createUserDto()

        // Act
        val result = userDto.toDomain()

        // Assert
        assertEquals(userDto.id, result.id)
    }

    @Test
    fun `toDomain should map name email and phone correctly`() {
        // Arrange
        val userDto = createUserDto()

        // Act
        val result = userDto.toDomain()

        // Assert
        assertEquals(userDto.name, result.name)
        assertEquals(userDto.email, result.email)
        assertEquals(userDto.phone, result.phone)
    }

    @Test
    fun `toDomain should generate correct profile url`() {
        // Arrange
        val userDto = createUserDto()

        // Act
        val result = userDto.toDomain()

        // Assert
        assertEquals(
            "https://xsgames.co/randomusers/assets/avatars/female/1.jpg",
            result.profileUrl
        )
    }

    @Test
    fun `toDomain should format address correctly`() {
        // Arrange
        val userDto = createUserDto()

        // Act
        val result = userDto.toDomain()

        // Assert
        assertEquals(
            "Apt. 556, 71 Street, New York",
            result.address
        )
    }

    @Test
    fun `toDomain should map all fields correctly`() {
        // Arrange
        val userDto = createUserDto()

        // Act
        val result = userDto.toDomain()

        // Assert
        assertEquals(
            User(
                id = 1,
                name = "John",
                email = "john@example.com",
                phone = "9990980332",
                profileUrl = "https://xsgames.co/randomusers/assets/avatars/female/1.jpg",
                address = "Apt. 556, 71 Street, New York"
            ),
            result
        )
    }

    private fun createUserDto(): UserDto {
        return UserDto(
            id = 1,
            name = "John",
            email = "john@example.com",
            phone = "9990980332",
            address = AddressDto(
                street = "71 Street",
                suite = "Apt. 556",
                city = "New York",
                zipcode = "10001",
                geo = GeoDto(
                    lat = "40.7128",
                    lng = "-74.0060"
                )
            )
        )
    }
}
