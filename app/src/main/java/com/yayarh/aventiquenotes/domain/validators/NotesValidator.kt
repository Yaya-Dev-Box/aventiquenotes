package com.yayarh.aventiquenotes.domain.validators

import com.yayarh.aventiquenotes.R
import com.yayarh.aventiquenotes.utils.UiText

object NotesValidator {

    fun noteCreationRequestIsValid(title: String): ValidationResult {
        val isValid = title.isNotBlank()
        val errorMessage = UiText.from(if (isValid) R.string.empty else R.string.please_provide_title)
        return ValidationResult(isValid, errorMessage)
    }

}