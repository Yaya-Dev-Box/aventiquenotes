package com.yayarh.aventiquenotes.domain.models

import java.time.LocalDateTime

data class NoteModel(
    val id: Long,
    val title: String,
    val isCompleted: Boolean,
    val creationDate: LocalDateTime
)