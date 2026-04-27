package com.siddik.notesapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.siddik.notesapp.NotesApplication
import com.siddik.notesapp.presentation.add_edit_note.AddEditNoteScreen
import com.siddik.notesapp.presentation.add_edit_note.AddEditNoteViewModel
import com.siddik.notesapp.presentation.add_edit_note.AddEditNoteViewModelFactory
import com.siddik.notesapp.presentation.notes.NoteViewModel
import com.siddik.notesapp.presentation.notes.NoteViewModelFactory
import com.siddik.notesapp.presentation.notes.NotesScreen

@Composable
fun NavGraph(application: NotesApplication, modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.NotesList.route,
        modifier = modifier
    ) {
        composable(Screen.NotesList.route) {
            val viewModel = viewModel<NoteViewModel>(
                factory = NoteViewModelFactory(application.repository)
            )
            NotesScreen(navController = navController, viewModel = viewModel)
        }

        composable(
            route = Screen.AddEditNote.route + "?noteId={noteId}&noteColor={noteColor}",
            arguments = listOf(
                navArgument("noteId") {
                    type = NavType.IntType
                    defaultValue = -1
                },
                navArgument("noteColor") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { entry ->
            val noteId = entry.arguments?.getInt("noteId") ?: -1
            val noteColor = entry.arguments?.getInt("noteColor") ?: -1
            val viewModel = viewModel<AddEditNoteViewModel>(
                factory = AddEditNoteViewModelFactory(application.repository, noteId, noteColor)
            )
            AddEditNoteScreen(navController = navController, viewModel = viewModel)
        }
    }
}
