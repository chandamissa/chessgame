package pieces

import board.Board
import chess.ChessPiece
import chess.Colour

class King (board: Board, colour: Colour) : ChessPiece(board, colour) {
    override fun possibleMoves(): Array<BooleanArray> =
        Array(board.rows) { BooleanArray(board.columns) }

    override fun toString(): String {
        return "K"
    }
}
