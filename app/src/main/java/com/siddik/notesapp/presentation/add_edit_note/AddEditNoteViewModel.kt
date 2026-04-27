package com.siddik.notesapp.presentation.add_edit_note

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.siddik.notesapp.data.local.Note
import com.siddik.notesapp.data.repository.NoteRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddEditNoteViewModel(
    private val repository: NoteRepository,
    private val noteId: Int,
    private val initialColor: Int
) : ViewModel() {

    private val _state = MutableStateFlow(AddEditNoteState())
    val state: StateFlow<AddEditNoteState> = _state.asStateFlow()

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    private var currentNoteId: Int? = null

    init {
        if (noteId != -1) {
            viewModelScope.launch {
                repository.getNoteById(noteId)?.also { note ->
                    currentNoteId = note.id
                    _state.update {
                        it.copy(
                            title = it.title.copy(
                                text = note.title,
                                isHintVisible = note.title.isBlank()
                            ),
                            content = it.content.copy(
                                text = note.content,
                                isHintVisible = note.content.isBlank()
                            ),
                            noteColor = note.color
                        )
                    }
                }
            }
        } else if (initialColor != -1) {
            _state.update { it.copy(noteColor = initialColor) }
        }
    }

    fun onEvent(event: AddEditNoteEvent) {
        when (event) {
            is AddEditNoteEvent.EnteredTitle -> {
                _state.update { it.copy(title = it.title.copy(text = event.value)) }
            }
            is AddEditNoteEvent.ChangeTitleFocus -> {
                _state.update {
                    it.copy(
                        title = it.title.copy(
                            isHintVisible = !event.focusState.isFocused && it.title.text.isBlank()
                        )
                    )
                }
            }
            is AddEditNoteEvent.EnteredContent -> {
                _state.update { it.copy(content = it.content.copy(text = event.value)) }
            }
            is AddEditNoteEvent.ChangeContentFocus -> {
                _state.update {
                    it.copy(
                        content = it.content.copy(
                            isHintVisible = !event.focusState.isFocused && it.content.text.isBlank()
                        )
                    )
                }
            }
            is AddEditNoteEvent.ChangeColor -> {
                _state.update { it.copy(noteColor = event.color) }
            }
            is AddEditNoteEvent.SaveNote -> {
                viewModelScope.launch {
                    val title = _state.value.title.text.trim()
                    val content = _state.value.content.text.trim()
                    if (title.isBlank() && content.isBlank()) {
                        _eventFlow.emit(UiEvent.ShowSnackbar("Note cannot be empty"))
                        return@launch
                    }
                    repository.insertNote(
                        Note(
                            id = currentNoteId ?: 0,
                            title = title,
                            content = content,
                            timestamp = System.currentTimeMillis(),
                            color = _state.value.noteColor
                        )
                    )
                    _eventFlow.emit(UiEvent.SaveNote)
                }
            }
        }
    }

    sealed class UiEvent {
        data class ShowSnackbar(val message: String) : UiEvent()
        object SaveNote : UiEvent()
    }
}
