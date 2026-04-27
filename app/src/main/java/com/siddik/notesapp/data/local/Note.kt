package com.siddik.notesapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    val timestamp: Long,
    val color: Int
) {
    companion object {
        val noteColors = listOf(
            0xFFFF8A80.toInt(), // Red
            0xFFFFD180.toInt(), // Orange
            0xFFFFFF8D.toInt(), // Yellow
            0xFF69F0AE.toInt(), // Green
            0xFF80D8FF.toInt(), // Blue
            0xFFB388FF.toInt(), // Purple
            0xFFFF80AB.toInt(), // Pink
            0xFFCFD8DC.toInt(), // Gray
        )
    }
}
