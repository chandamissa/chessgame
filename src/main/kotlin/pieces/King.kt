package pieces

import board.Board
import board.Position
import chess.ChessMatch
import chess.ChessPiece
import chess.Colour

class King(board: Board, colour: Colour, private val chessMatch: ChessMatch) : ChessPiece(board, colour) {

    private fun canMove(position: Position): Boolean {
        val p = board.piece(position) as? ChessPiece
        return p == null || p.colour != colour
    }

    private fun testRookCastling(position: Position): Boolean {
        val piece = board.piece(position) as? ChessPiece
        return piece != null && piece is Rook && piece.colour == colour && piece.moveCount == 0
    }

    private fun castling(mat: Array<BooleanArray>, currentPos: Position) {
        if (moveCount == 0 && !chessMatch.check) {

            val opponentColour = if (colour == Colour.WHITE) Colour.BLACK else Colour.WHITE

            // #castling kingside rook
            val posT1 = Position(currentPos.row, currentPos.col + 3)
            if (testRookCastling(posT1)) {
                val p1 = Position(currentPos.row, currentPos.col + 1)
                val p2 = Position(currentPos.row, currentPos.col + 2)


                if (board.piece(p1) == null && board.piece(p2) == null &&
                    !chessMatch.isPositionAttacked(p1, opponentColour) &&
                    !chessMatch.isPositionAttacked(p2, opponentColour)
                ) {
                    mat[currentPos.row][currentPos.col + 2] = true
                }
            }

            // #castling queenside rook
            val posT2 = Position(currentPos.row, currentPos.col - 4)
            if (testRookCastling(posT2)) {
                val p1 = Position(currentPos.row, currentPos.col - 1)
                val p2 = Position(currentPos.row, currentPos.col - 2)
                val p3 = Position(currentPos.row, currentPos.col - 3)

                // Caminho vazio E casas p1 e p2 seguras (a p3 não precisa de estar segura nas regras)
                if (board.piece(p1) == null && board.piece(p2) == null && board.piece(p3) == null &&
                    !chessMatch.isPositionAttacked(p1, opponentColour) &&
                    !chessMatch.isPositionAttacked(p2, opponentColour)
                ) {
                    mat[currentPos.row][currentPos.col - 2] = true
                }
            }
        }
    }

    override fun possibleMoves(): Array<BooleanArray> {
        val mat = Array(board.rows) { BooleanArray(board.columns) }
        val currentPos = position ?: return mat

        val directions = arrayOf(
            Pair(-1, 0),  // Above
            Pair(1, 0),   // Below
            Pair(0, -1),  // Left
            Pair(0, 1),   // Right
            Pair(-1, -1), // Diagonal Upper-Left
            Pair(1, -1),  // Diagonal Lower-Left
            Pair(-1, 1),  // Diagonal Upper-Right
            Pair(1, 1)    // Diagonal Lower-Right
        )

        for ((rowOffset, colOffset) in directions) {
            val p = Position(currentPos.row + rowOffset, currentPos.col + colOffset)
            if (board.positionExists(p) && canMove(p)) {
                mat[p.row][p.col] = true
            }
        }

        castling(mat, currentPos)

        return mat
    }

    override fun toString(): String {
        return "K"
    }
}