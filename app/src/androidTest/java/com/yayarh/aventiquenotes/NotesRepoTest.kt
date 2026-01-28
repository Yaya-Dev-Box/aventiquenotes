package com.yayarh.aventiquenotes

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.yayarh.aventiquenotes.data.AppDatabase
import com.yayarh.aventiquenotes.domain.repos.NotesRepo
import com.yayarh.aventiquenotes.domain.repos.NotesRepoImpl
import com.yayarh.aventiquenotes.utils.getOrEmpty
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import java.io.IOException

class NotesRepoTest {

    private lateinit var db: AppDatabase
    private lateinit var notesRepo: NotesRepo

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        notesRepo = NotesRepoImpl(db.notesDao())
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    @Test
    fun noteFetchingWithFilters() = runTest {
        notesRepo.addNote("First Completed")
        notesRepo.addNote("Second Non-Completed")
        notesRepo.addNote("Third")

        notesRepo.toggleNoteCompletenessStatus(1L)

        val allNotes = notesRepo.getNotesList().firstOrNull().getOrEmpty()
        val completedNotes = notesRepo.getNotesList(isCompletedFilter = true).firstOrNull().getOrEmpty()
        val nonCompletedNotes = notesRepo.getNotesList(isCompletedFilter = false).firstOrNull().getOrEmpty()

        assert(allNotes.size == 3)
        assert(completedNotes.size == 1)
        assert(nonCompletedNotes.size == 2)
    }

    @Test
    fun noteCreation() = runTest {
        notesRepo.addNote("")
        notesRepo.addNote("Actual first")
        notesRepo.addNote("   ")
        notesRepo.addNote(" Second")

        val notesList = notesRepo.getNotesList().firstOrNull().getOrEmpty()

        assert(notesList.size == 2)
        assert(notesList[0].title == " Second") { "Expected the last created item to be returned first, since the list should be sorted by creation date" }
        assert(notesList[1].title == "Actual first")
    }

    @Test
    fun noteCompletenessToggle() = runTest {
        notesRepo.addNote("First")
        notesRepo.addNote("Second")

        notesRepo.toggleNoteCompletenessStatus(1L)
        notesRepo.toggleNoteCompletenessStatus(2L)

        val firstNotesList = notesRepo.getNotesList().firstOrNull().getOrEmpty()
        assert(firstNotesList.all { it.isCompleted })

        notesRepo.toggleNoteCompletenessStatus(1L)
        val secondNotesList = notesRepo.getNotesList().firstOrNull().getOrEmpty()

        assert(!secondNotesList.first { it.id == 1L }.isCompleted)
        assert(secondNotesList.first { it.id == 2L }.isCompleted)
    }

    @Test
    fun noteDeletionTest() = runTest {
        notesRepo.addNote("First")

        notesRepo.deleteNote(1L)

        val notesList = notesRepo.getNotesList().firstOrNull().getOrEmpty()
        assert(notesList.isEmpty())
    }

}