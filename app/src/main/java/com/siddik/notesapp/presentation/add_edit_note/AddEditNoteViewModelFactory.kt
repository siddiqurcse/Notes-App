package com.siddik.notesapp.presentation.add_edit_note

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.siddik.notesapp.data.repository.NoteRepository

class AddEditNoteViewModelFactory(
    private val repository: NoteRepository,
    private val noteId: Int,
    private val initialColor: Int
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddEditNoteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AddEditNoteViewModel(repository, noteId, initialColor) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
