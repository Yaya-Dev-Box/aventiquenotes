package com.yayarh.aventiquenotes.domain.validators

import com.yayarh.aventiquenotes.utils.UiText

/** Class to be used with validation functions to describes whether the provided data was valid or not
 * @param isValid Whether the data is valid or not
 * @param errorMessage The validation error message if the data is invalid, should be empty if it's valid
 */
data class ValidationResult(val isValid: Boolean, val errorMessage: UiText)
