package com.yayarh.aventiquenotes

import com.yayarh.aventiquenotes.domain.validators.NotesValidator
import org.junit.Test

class NotesValidatorTest {

    @Test
    fun `note is invalid with empty title`() {
        val emptyTitleResult = NotesValidator.noteCreationRequestIsValid("")
        val blankTitleResult = NotesValidator.noteCreationRequestIsValid(" ")

        assert(!emptyTitleResult.isValid)
        assert(!blankTitleResult.isValid)
    }

    @Test
    fun `note is valid with non-blank title`() {
        val nonBlankTitleResult = NotesValidator.noteCreationRequestIsValid("Dummy Title")

        assert(nonBlankTitleResult.isValid)
    }

}