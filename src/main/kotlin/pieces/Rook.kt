package chandamissa.pieces

import chandamissa.boardgame.Board
import chandamissa.chess.ChessPiece
import chandamissa.chess.Colour

class Rook (board: Board, colour: Colour) : ChessPiece(board, colour) {
    override fun possibleMoves(): Array<BooleanArray> {
        TODO("Not yet implemented")
    }

    override fun toString(): String {
        return "R"
    }

}