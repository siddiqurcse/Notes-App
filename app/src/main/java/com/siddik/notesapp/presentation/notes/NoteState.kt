package com.siddik.notesapp.presentation.notes

import com.siddik.notesapp.data.local.Note
import com.siddik.notesapp.domain.model.NoteOrder
import com.siddik.notesapp.domain.model.OrderType

data class NoteState(
    val notes: List<Note> = emptyList(),
    val noteOrder: NoteOrder = NoteOrder.Date(OrderType.Descending),
    val isOrderSectionVisible: Boolean = false,
    val searchQuery: String = ""
)
