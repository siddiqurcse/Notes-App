package com.siddik.notesapp.data.repository

import com.siddik.notesapp.data.local.Note
import com.siddik.notesapp.data.local.NoteDao
import com.siddik.notesapp.domain.model.NoteOrder
import com.siddik.notesapp.domain.model.OrderType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NoteRepositoryImpl(private val dao: NoteDao) : NoteRepository {

    override fun getNotes(noteOrder: NoteOrder): Flow<List<Note>> {
        return when (noteOrder) {
            is NoteOrder.Date -> dao.getAllNotesByDate().map { notes ->
                when (noteOrder.orderType) {
                    is OrderType.Ascending -> notes.sortedBy { it.timestamp }
                    is OrderType.Descending -> notes.sortedByDescending { it.timestamp }
                }
            }
            is NoteOrder.Title -> dao.getAllNotesByTitle().map { notes ->
                when (noteOrder.orderType) {
                    is OrderType.Ascending -> notes.sortedBy { it.title.lowercase() }
                    is OrderType.Descending -> notes.sortedByDescending { it.title.lowercase() }
                }
            }
            is NoteOrder.Color -> dao.getAllNotesByColor().map { notes ->
                when (noteOrder.orderType) {
                    is OrderType.Ascending -> notes.sortedBy { it.color }
                    is OrderType.Descending -> notes.sortedByDescending { it.color }
                }
            }
        }
    }

    override fun searchNotes(query: String): Flow<List<Note>> = dao.searchNotes(query)

    override suspend fun getNoteById(id: Int): Note? = dao.getNoteById(id)

    override suspend fun insertNote(note: Note) = dao.insertNote(note)

    override suspend fun deleteNote(note: Note) = dao.deleteNote(note)
}
