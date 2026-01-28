package com.yayarh.aventiquenotes.utils

import androidx.annotation.StringRes
import com.yayarh.aventiquenotes.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

fun String?.nullIfBlank() = if (this.isNullOrBlank()) null else this

suspend fun <T> safeApiCall(apiCall: suspend () -> T): Result<T> = withContext(Dispatchers.IO) {
    return@withContext try {
        Result.success(apiCall())
    } catch (e: Exception) {
        Result.failure(e)
    }
}

/** Extracts the error message from our [Result] and returns it as a [UiText].
 *
 * @param [defaultMsg] The error message to show in case the one from the [Result] was invalid
 */
fun <T> Result<T>.errorAsUiText(@StringRes defaultMsg: Int = R.string.unknown_error): UiText = UiText.fromOrDefault(exceptionOrNull()?.localizedMessage, defaultMsg)

fun <T> Result<List<T>>?.getOrEmpty(): List<T> = this?.getOrNull().orEmpty()