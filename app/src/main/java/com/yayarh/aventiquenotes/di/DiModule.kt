package com.yayarh.aventiquenotes.di

import android.content.Context
import androidx.room.Room
import com.yayarh.aventiquenotes.data.AppDatabase
import com.yayarh.aventiquenotes.data.daos.NotesDao
import com.yayarh.aventiquenotes.domain.repos.NotesRepo
import com.yayarh.aventiquenotes.domain.repos.NotesRepoImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object DiModule {

    @Singleton
    @Provides
    fun providedAppDatabase(@ApplicationContext ctx: Context): AppDatabase = Room.databaseBuilder(
        context = ctx,
        klass = AppDatabase::class.java,
        name = AppDatabase.DATABASE_NAME
    ).build()

    @Singleton
    @Provides
    fun provideNotesDao(db: AppDatabase): NotesDao = db.notesDao()

    @Singleton
    @Provides
    fun providesNotesRepo(notesDao: NotesDao): NotesRepo = NotesRepoImpl(notesDao)

}