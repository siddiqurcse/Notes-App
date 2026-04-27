package com.siddik.notesapp.presentation.add_edit_note

data class NoteTextFieldState(
    val text: String = "",
    val hint: String = "",
    val isHintVisible: Boolean = true
)

data class AddEditNoteState(
    val title: NoteTextFieldState = NoteTextFieldState(hint = "Note title..."),
    val content: NoteTextFieldState = NoteTextFieldState(hint = "Start typing your note..."),
    val noteColor: Int = 0xFFFFFF8D.toInt()
)
