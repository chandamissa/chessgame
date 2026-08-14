package chess

import board.Board
import board.Piece
import board.Position

abstract class ChessPiece(
    board: Board,
    val colour: Colour
) : Piece(board) {

    private var moveCount: Int = 0

    protected fun isThereOpponentPiece(position: Position): Boolean {
        val p = board.piece(position) as? ChessPiece
        return (p != null && p.colour != colour)
    }

    val chessPosition: ChessPosition?
        get() = position?.let { ChessPosition.fromPosition(it) }

}