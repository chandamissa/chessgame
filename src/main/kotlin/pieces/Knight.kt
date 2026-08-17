package pieces

import board.*
import chess.*

class Knight(board: Board, colour: Colour) : ChessPiece(board, colour) {

    private fun canMove(position: Position): Boolean {
        val p = board.piece(position) as? ChessPiece
        return p == null || p.colour != colour
    }

    override fun possibleMoves(): Array<BooleanArray> {
        val mat = Array(board.rows) { BooleanArray(board.columns) }

        val currentPos = position ?: return mat

        val directions = arrayOf(
            Pair(-1, -2), // Up 1, Left 2
            Pair(-2, -1), // Up 2, Left 1
            Pair(-2, 1),  // Up 2, Right 1
            Pair(-1, 2),  // Up 1, Right 2
            Pair(1, 2),   // Down 1, Right 2
            Pair(2, 1),   // Down 2, Right 1
            Pair(2, -1),  // Down 2, Left 1
            Pair(1, -2)   // Down 1, Left 2
        )

        for ((rowOffset, colOffset) in directions) {
            val p = Position(currentPos.row + rowOffset, currentPos.col + colOffset)

            if (board.positionExists(p) && canMove(p)) {
                mat[p.row][p.col] = true
            }
        }
        return mat
    }

    override fun toString(): String {
        return "N"
    }
}
