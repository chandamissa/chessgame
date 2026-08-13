package pieces

import board.Board
import board.Position
import chess.ChessPiece
import chess.Colour

class King(board: Board, colour: Colour) : ChessPiece(board, colour) {

    private fun canMove(position: Position): Boolean {
        val p = board.piece(position) as? ChessPiece
        return p == null || p.colour != colour
    }

    override fun possibleMoves(): Array<BooleanArray> {
        val mat = Array(board.rows) { BooleanArray(board.columns) }

        val currentPos = position ?: return mat

        val directions = arrayOf(
            Pair(-1, 0), // Above (row - 1)
            Pair(1, 0),  // Below (row + 1)
            Pair(0, -1), // Left (col - 1)
            Pair(0, 1),   // Right (col +1)
            Pair(-1, -1), // Diagonal Upper-Left (row - 1, col - 1)
            Pair(1, -1), // Diagonal Lower-Left (row + 1, col - 1)
            Pair(-1, 1), // Diagonal Upper-Right (row -1, col + 1)
            Pair(1, 1), // Diagonal Lower-Right (row + 1, col + 1)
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
        return "K"
    }
}
