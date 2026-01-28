package com.yayarh.aventiquenotes.domain.repos

import com.yayarh.aventiquenotes.data.daos.NotesDao
import com.yayarh.aventiquenotes.data.models.NoteEntity
import com.yayarh.aventiquenotes.domain.models.NoteModel
import com.yayarh.aventiquenotes.domain.validators.NotesValidator
import com.yayarh.aventiquenotes.utils.safeApiCall
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class NotesRepoImpl @Inject constructor(private val notesDao: NotesDao) : NotesRepo {


    override fun getNotesList(isCompletedFilter : Boolean?): Flow<Result<List<NoteModel>>> {
        return notesDao.getAllNotes(isCompletedFilter).map { list ->
            val sortedList = list.map { note -> note.toNoteModel() }.sortedByDescending { it.creationDate }
            Result.success(sortedList)
        }.catch { e ->
            e.printStackTrace()
            Result.failure<List<NoteModel>>(e)
        }.flowOn(Dispatchers.IO)
    }

    override suspend fun addNote(title: String): Result<Unit> = safeApiCall {
        val validationResult = NotesValidator.noteCreationRequestIsValid(title)
        // TODO: Throw an exception with a meaningful error message when the title is empty */
        /** If the data isn't valid just throw an exception and stop */
        if (!validationResult.isValid) throw Exception()

        val noteCreationRequest = NoteEntity(
            /** The ID should always be zero when creating a new note, so that Room can autogenerate it */
            id = 0,
            title = title,
            isCompleted = false,
            creationDateEpochMilliSecond = System.currentTimeMillis()
        )

        notesDao.addNote(noteCreationRequest)
    }

    override suspend fun toggleNoteCompletenessStatus(noteId: Long): Result<Unit> = safeApiCall {
        notesDao.toggleNoteCompletenessStatus(noteId)
    }

    override suspend fun deleteNote(noteId: Long): Result<Unit> = safeApiCall {
        notesDao.deleteNote(noteId)
    }

}