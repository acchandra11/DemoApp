package com.example.demo.data.repository

import com.example.demo.data.remote.api.UserApiService
import com.example.demo.data.remote.dto.AddressDto
import com.example.demo.data.remote.dto.GeoDto
import com.example.demo.data.remote.dto.UserDto
import com.example.demo.domain.result.AppResult
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class UserRepositoryImplTest {

    private lateinit var api: UserApiService
    private lateinit var repository: UserRepositoryImpl

    @Before
    fun setup() {
        api = mockk()
        repository = UserRepositoryImpl(api)
    }

    @Test
    fun `getUsers should return success when api returns users`() = runTest {

        // Arrange
        val userDtos = listOf(
            UserDto(
                id = 1,
                name = "John",
                email = "john@example.com",
                phone = "9990980332",
                address = AddressDto(
                    street = "15/27",
                    suite = "Sec 44",
                    city = "Noida",
                    zipcode = "201301",
                    geo = GeoDto(
                        lat = "28.5355",
                        lng = "77.3910"
                    )
                )
            ),
            UserDto(
                id = 2,
                name = "David",
                email = "david@example.com",
                phone = "9990980332",
                address = AddressDto(
                    street = "15/27",
                    suite = "Sec 44",
                    city = "Noida",
                    zipcode = "201301",
                    geo = GeoDto(
                        lat = "28.5355",
                        lng = "77.3910"
                    )
                )
            )
        )

        coEvery {
            api.getUsers()
        } returns userDtos

        // Act
        val result = repository.getUsers().first()

        // Assert
        assertTrue(result is AppResult.Success)

        val users = (result as AppResult.Success).data

        assertEquals(2, users.size)
        assertEquals("John", users[0].name)
        assertEquals("David", users[1].name)

        coVerify(exactly = 1) {
            api.getUsers()
        }
    }

    @Test
    fun `getUsers should return error when api throws IOException`() = runTest {

        // Arrange
        coEvery {
            api.getUsers()
        } throws okio.IOException("Network error")

        // Act
        val result = repository.getUsers().first()

        // Assert
        assertTrue(result is AppResult.Error)

        val error = result as AppResult.Error

        assertEquals(
            "Check your internet connection",
            error.message
        )

        coVerify(exactly = 1) {
            api.getUsers()
        }
    }

    @Test
    fun `getUsers should return error when api throws unexpected exception`() = runTest {

        // Arrange
        coEvery {
            api.getUsers()
        } throws RuntimeException("Something went wrong")

        // Act
        val result = repository.getUsers().first()

        // Assert
        assertTrue(result is AppResult.Error)

        val error = result as AppResult.Error

        assertEquals(
            "Something went wrong",
            error.message
        )
    }

    @Test
    fun `getUserById should return success when api returns user`() = runTest {

        // Arrange
        val userId = 1

        val userDto = UserDto(
            id = userId,
            name = "John",
            email = "john@example.com",
            phone = "9990980332",
            address = AddressDto(
                street = "15/27",
                suite = "Sec 44",
                city = "Noida",
                zipcode = "201301",
                geo = GeoDto(
                    lat = "28.5355",
                    lng = "77.3910"
                )
            )
        )

        coEvery {
            api.getUserById(userId)
        } returns userDto

        // Act
        val result = repository.getUserById(userId).first()

        // Assert
        assertTrue(result is AppResult.Success)

        val user = (result as AppResult.Success).data

        assertEquals(userId, user.id)
        assertEquals("John", user.name)
        assertEquals("john@example.com", user.email)

        coVerify(exactly = 1) {
            api.getUserById(userId)
        }
    }

    @Test
    fun `getUserById should return error when api throws IOException`() = runTest {

        // Arrange
        val userId = 1

        coEvery {
            api.getUserById(userId)
        } throws okio.IOException("Network error")

        // Act
        val result = repository.getUserById(userId).first()

        // Assert
        assertTrue(result is AppResult.Error)

        val error = result as AppResult.Error

        assertEquals(
            "Check your internet connection",
            error.message
        )
    }

    @Test
    fun `getUserById should pass correct userId to api`() = runTest {

        // Arrange
        val userId = 10

        coEvery {
            api.getUserById(any())
        } returns UserDto(
            id = userId,
            name = "David",
            email = "david@example.com",
            phone = "9990980332",
            address = AddressDto(
                street = "15/27",
                suite = "Sec 44",
                city = "Noida",
                zipcode = "201301",
                geo = GeoDto(
                    lat = "28.5355",
                    lng = "77.3910"
                )
            )
        )

        // Act
        repository.getUserById(userId).first()

        // Assert
        coVerify(exactly = 1) {
            api.getUserById(10)
        }
    }
}