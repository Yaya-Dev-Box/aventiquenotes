package com.yayarh.aventiquenotes.mocks

import com.yayarh.aventiquenotes.domain.models.NoteModel
import com.yayarh.aventiquenotes.domain.repos.NotesRepo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.LocalDateTime

/** Extendable fake [NotesRepo] class to be used for previews and mocks, please do not use for unit tests */
open class FakeNotesRepo : NotesRepo {

    var notesList: List<NoteModel> = listOf(
        NoteModel(id = 1L, title = "Appeler le veterinaire", isCompleted = false, creationDate = LocalDateTime.now().minusMinutes(15)),
        NoteModel(id = 2L, title = "Preparer la presentation V1", isCompleted = false, creationDate = LocalDateTime.now().minusMinutes(30)),
        NoteModel(id = 3L, title = "Acheter du lait", isCompleted = true, creationDate = LocalDateTime.now().minusMinutes(42)),
        NoteModel(id = 4L, title = "Reserver le restaurant", isCompleted = false, creationDate = LocalDateTime.now().minusMinutes(60)),
        NoteModel(id = 5L, title = "Review project proposal with very long title for compose preview testing", isCompleted = false, creationDate = LocalDateTime.now().minusMinutes(1)),
    ).sortedByDescending { it.creationDate }


    override fun getNotesList(isCompletedFilter : Boolean?): Flow<Result<List<NoteModel>>> {
        return flowOf(Result.success(notesList.filter { if (isCompletedFilter == null) true else it.isCompleted == isCompletedFilter }))
    }

    override suspend fun addNote(title: String): Result<Unit> {
        val newNote = NoteModel(
            id = System.currentTimeMillis(),
            title = title,
            isCompleted = false,
            creationDate = LocalDateTime.now()
        )

        notesList = notesList + newNote
        return Result.success(Unit)
    }

    override suspend fun toggleNoteCompletenessStatus(noteId: Long): Result<Unit> {
        notesList = notesList.toMutableList().apply {
            val indexOfNote = indexOfFirst { it.id == noteId }
            val noteToModify = this[indexOfNote]

            removeAt(indexOfNote)
            add(indexOfNote, noteToModify.copy(isCompleted = !noteToModify.isCompleted))
        }
        return Result.success(Unit)
    }

    override suspend fun deleteNote(noteId: Long): Result<Unit> {
        notesList = notesList.filter { it.id != noteId }
        return Result.success(Unit)
    }

}