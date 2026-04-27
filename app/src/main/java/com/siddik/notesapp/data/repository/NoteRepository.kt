package com.siddik.notesapp.data.repository

import com.siddik.notesapp.data.local.Note
import com.siddik.notesapp.domain.model.NoteOrder
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun getNotes(noteOrder: NoteOrder): Flow<List<Note>>
    fun searchNotes(query: String): Flow<List<Note>>
    suspend fun getNoteById(id: Int): Note?
    suspend fun insertNote(note: Note)
    suspend fun deleteNote(note: Note)
}
