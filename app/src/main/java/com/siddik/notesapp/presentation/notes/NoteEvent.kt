package com.siddik.notesapp.presentation.notes

import com.siddik.notesapp.data.local.Note
import com.siddik.notesapp.domain.model.NoteOrder

sealed class NoteEvent {
    data class Order(val noteOrder: NoteOrder) : NoteEvent()
    data class DeleteNote(val note: Note) : NoteEvent()
    data class SearchQuery(val query: String) : NoteEvent()
    object RestoreNote : NoteEvent()
    object ToggleOrderSection : NoteEvent()
}
