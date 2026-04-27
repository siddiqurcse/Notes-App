package com.siddik.notesapp.domain.model

sealed class NoteOrder(val orderType: OrderType) {
    class Date(orderType: OrderType = OrderType.Descending) : NoteOrder(orderType)
    class Title(orderType: OrderType = OrderType.Ascending) : NoteOrder(orderType)
    class Color(orderType: OrderType = OrderType.Ascending) : NoteOrder(orderType)

    fun copy(orderType: OrderType): NoteOrder = when (this) {
        is Date -> Date(orderType)
        is Title -> Title(orderType)
        is Color -> Color(orderType)
    }
}
