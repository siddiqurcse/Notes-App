package com.siddik.notesapp.domain.model

sealed class OrderType {
    object Ascending : OrderType()
    object Descending : OrderType()
}
