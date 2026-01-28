package com.yayarh.aventiquenotes.data.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.yayarh.aventiquenotes.domain.models.NoteModel
import java.time.LocalDateTime
import java.time.ZoneOffset

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "isCompleted")
    val isCompleted: Boolean,
    @ColumnInfo(name = "creationDate")
    val creationDateEpochMilliSecond: Long,
) {

    fun toNoteModel() : NoteModel {
        return NoteModel(
            id = id,
            title = title,
            isCompleted = isCompleted,
            creationDate = LocalDateTime.ofEpochSecond(creationDateEpochMilliSecond, 0, ZoneOffset.UTC)
        )
    }

}
