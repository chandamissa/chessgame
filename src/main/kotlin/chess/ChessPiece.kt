package chandamissa.chess

import chandamissa.boardgame.Board
import chandamissa.boardgame.Piece

abstract class ChessPiece(
    board: Board,
    private val colour: Colour
) : Piece(board) {

    private var moveCount: Int = 0

}