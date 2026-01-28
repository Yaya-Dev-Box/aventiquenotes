package com.yayarh.aventiquenotes.utils

import android.content.Context
import androidx.annotation.StringRes

sealed interface UiText {
    class StringResource(@param:StringRes val res: Int, vararg val args: Any) : UiText
    class StringValue(val value: String) : UiText

    companion object {
        fun fromOrDefault(value: String?, @StringRes default: Int): UiText = value.nullIfBlank()?.let { StringValue(it) } ?: StringResource(default, "")

        fun from(@StringRes res: Int, args: Any = Unit): UiText = StringResource(res, args)

        fun empty(): UiText = StringValue("")

        fun UiText.getText(context: Context): String = when (this) {
            is StringResource -> context.getString(res, *args)
            is StringValue -> value
        }

    }

}