package chandamissa.chess

import chandamissa.boardgame.Board
import chandamissa.boardgame.Position
import chandamissa.pieces.King
import chandamissa.pieces.Rook

class ChessMatch {

    private val board = Board(8, 8)

    init {
        initialSetup()
    }

    fun getPieces(): Array<Array<ChessPiece?>> {
        // Cria matriz 8x8 de peças
        val mat = Array(board.rows) { arrayOfNulls<ChessPiece>(board.columns) }

        for (i in 0 until board.rows) {
            for (j in 0 until board.columns) {
                mat[i][j] = board.piece(i, j) as ChessPiece?
            }
        }

        return mat
    }

    private fun initialSetup() {
        board.placePiece(Rook(board, Colour.WHITE), Position(2, 1))
        board.placePiece(King(board, Colour.BLACK), Position(0, 4))
        board.placePiece(King(board, Colour.WHITE), Position(7, 4))
    }
}