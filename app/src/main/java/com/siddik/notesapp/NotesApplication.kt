package com.siddik.notesapp

import android.app.Application
import androidx.room.Room
import com.siddik.notesapp.data.local.NoteDatabase
import com.siddik.notesapp.data.repository.NoteRepository
import com.siddik.notesapp.data.repository.NoteRepositoryImpl

class NotesApplication : Application() {

    val database: NoteDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            NoteDatabase::class.java,
            NoteDatabase.DATABASE_NAME
        ).build()
    }

    val repository: NoteRepository by lazy {
        NoteRepositoryImpl(database.noteDao())
    }
}
