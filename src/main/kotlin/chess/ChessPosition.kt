package chess

import board.Position

data class ChessPosition(
    val column: Char,
    val row: Int
) {

    init {
        if (column !in 'a'..'h' || row !in 1..8) {
            throw ChessException("Error instantiating ChessPosition. Valid values are from a1 to h8.")
        }
    }

    override fun toString(): String {
        return "$column$row"
    }

    fun toPosition() = Position(8 - row, column - 'a')

    companion object {

        fun fromPosition(position: Position): ChessPosition {
            val column = ('a' + position.col)

            val row = 8 - position.row

            return ChessPosition(column, row)
        }
    }
}



