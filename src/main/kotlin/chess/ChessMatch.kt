package chess

import board.*
import chandamissa.pieces.*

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

    private fun placeNewPiece(column: Char, row: Int, piece: ChessPiece) {
        board.placePiece(piece, ChessPosition(column, row).toPosition())
    }

    private fun initialSetup() {
        placeNewPiece('b', 6, Rook(board, Colour.WHITE))
        placeNewPiece('e', 8, King(board, Colour.BLACK))
        placeNewPiece('e', 1, King(board, Colour.WHITE))
    }
}