package com.example.demo.data.core

import com.example.demo.domain.result.AppResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

suspend fun <T> safeApiCall(
    apiCall: suspend () -> T
): AppResult<T> {

    return withContext(Dispatchers.IO) {

        try {
            AppResult.Success(apiCall())

        } catch (e: CancellationException) {
            throw e

        } catch (e: HttpException) {
            AppResult.Error(
                message = e.message() ?: "Something went wrong",
                code = e.code()
            )

        } catch (_: IOException) {
            AppResult.Error(
                message = "Check your internet connection"
            )

        } catch (e: Exception) {
            AppResult.Error(
                message = e.message ?: "Something went wrong"
            )
        }
    }
}
