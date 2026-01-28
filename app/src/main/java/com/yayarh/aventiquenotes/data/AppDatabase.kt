package com.yayarh.aventiquenotes.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.yayarh.aventiquenotes.data.models.NoteEntity
import com.yayarh.aventiquenotes.data.daos.NotesDao

@Database(entities = [NoteEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    companion object {
        const val DATABASE_NAME = "aventique_notes_db"
    }

    abstract fun notesDao(): NotesDao
}