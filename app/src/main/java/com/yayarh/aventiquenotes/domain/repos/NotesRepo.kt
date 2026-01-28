package com.yayarh.aventiquenotes.domain.repos

import com.yayarh.aventiquenotes.domain.models.NoteModel
import kotlinx.coroutines.flow.Flow

interface NotesRepo {

    /** @param isCompletedFilter set to null to fetch all the notes, set to true or false to use as a filter for completed/non-completed notes */
    fun getNotesList(isCompletedFilter : Boolean? = null): Flow<Result<List<NoteModel>>>

    suspend fun addNote(title: String): Result<Unit>

    suspend fun toggleNoteCompletenessStatus(noteId: Long): Result<Unit>

    suspend fun deleteNote(noteId: Long) : Result<Unit>

}