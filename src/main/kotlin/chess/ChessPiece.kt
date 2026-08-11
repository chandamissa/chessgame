package chess

import board.Board
import board.Piece

abstract class  ChessPiece(
    board: Board,
    val colour: Colour
) : Piece(board) {

    private var moveCount: Int = 0

}