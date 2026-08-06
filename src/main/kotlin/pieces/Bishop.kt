package chandamissa.pieces

import board.Board
import chess.ChessPiece
import chess.Colour

class Bishop (board: Board, colour: Colour) : ChessPiece(board, colour) {
    override fun possibleMoves(): Array<BooleanArray> {
        TODO("Not yet implemented")
    }

    override fun toString(): String {
        return "B"
    }
}