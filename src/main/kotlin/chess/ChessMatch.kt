package chandamissa.chess

import chandamissa.boardgame.Board

class ChessMatch {

    private val board = Board(8, 8)

    fun getPieces(): Array<Array<ChessPiece?>> {
        // 1. Cria a matriz 8x8 de peças
        val mat = Array(board.rows) { arrayOfNulls<ChessPiece>(board.columns) }

        for (i in 0 until board.rows) {
            for (j in 0 until board.columns) {
                mat[i][j] = board.piece(i, j) as ChessPiece?
            }
        }

        return TODO("Provide the return value")
    }
    }