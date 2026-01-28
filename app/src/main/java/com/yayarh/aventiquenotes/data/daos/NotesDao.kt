package com.yayarh.aventiquenotes.data.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.yayarh.aventiquenotes.data.models.NoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NotesDao {

    /** @param isCompletedFilter set to null to fetch all the notes, set to true or false to filter for the completed/non-completed notes */
    @Query("SELECT * FROM notes WHERE (:isCompletedFilter IS NULL OR isCompleted == :isCompletedFilter) ORDER BY creationDate")
    fun getAllNotes(isCompletedFilter: Boolean?): Flow<List<NoteEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun addNote(notesDao: NoteEntity)

    @Query("UPDATE notes SET isCompleted = NOT isCompleted WHERE id=:noteId")
    suspend fun toggleNoteCompletenessStatus(noteId: Long)

    @Query("DELETE FROM notes WHERE id = :noteId")
    suspend fun deleteNote(noteId: Long)
}