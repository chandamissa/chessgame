package chess

import board.Board
import board.Piece
import board.Position

abstract class ChessPiece(
    board: Board,
    val colour: Colour
) : Piece(board) {

    var moveCount: Int = 0
        private set

    protected fun isThereOpponentPiece(position: Position): Boolean {
        val p = board.piece(position) as? ChessPiece
        return (p != null && p.colour != colour)
    }

    fun increaseMoveCount() = moveCount++
    fun decreaseMoveCount() = moveCount--

    val chessPosition: ChessPosition?
        get() = position?.let { ChessPosition.fromPosition(it) }

}