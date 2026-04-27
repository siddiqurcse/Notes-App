package com.siddik.notesapp.presentation.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.siddik.notesapp.data.local.Note
import com.siddik.notesapp.data.repository.NoteRepository
import com.siddik.notesapp.domain.model.NoteOrder
import com.siddik.notesapp.domain.model.OrderType
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NoteViewModel(private val repository: NoteRepository) : ViewModel() {

    private val _state = MutableStateFlow(NoteState())
    val state: StateFlow<NoteState> = _state.asStateFlow()

    private var recentlyDeletedNote: Note? = null
    private var getNotesJob: Job? = null

    init {
        getNotes(NoteOrder.Date(OrderType.Descending))
    }

    fun onEvent(event: NoteEvent) {
        when (event) {
            is NoteEvent.Order -> {
                if (state.value.noteOrder::class == event.noteOrder::class &&
                    state.value.noteOrder.orderType == event.noteOrder.orderType
                ) return
                if (_state.value.searchQuery.isBlank()) {
                    getNotes(event.noteOrder)
                }
                _state.update { it.copy(noteOrder = event.noteOrder) }
            }
            is NoteEvent.DeleteNote -> {
                viewModelScope.launch {
                    recentlyDeletedNote = event.note
                    repository.deleteNote(event.note)
                }
            }
            is NoteEvent.RestoreNote -> {
                viewModelScope.launch {
                    repository.insertNote(recentlyDeletedNote ?: return@launch)
                    recentlyDeletedNote = null
                }
            }
            is NoteEvent.ToggleOrderSection -> {
                _state.update { it.copy(isOrderSectionVisible = !it.isOrderSectionVisible) }
            }
            is NoteEvent.SearchQuery -> {
                _state.update { it.copy(searchQuery = event.query) }
                if (event.query.isBlank()) {
                    getNotes(_state.value.noteOrder)
                } else {
                    getNotesJob?.cancel()
                    getNotesJob = viewModelScope.launch {
                        repository.searchNotes(event.query).collectLatest { notes ->
                            _state.update { it.copy(notes = notes) }
                        }
                    }
                }
            }
        }
    }

    private fun getNotes(noteOrder: NoteOrder) {
        getNotesJob?.cancel()
        getNotesJob = viewModelScope.launch {
            repository.getNotes(noteOrder).collectLatest { notes ->
                _state.update { it.copy(notes = notes, noteOrder = noteOrder) }
            }
        }
    }
}
