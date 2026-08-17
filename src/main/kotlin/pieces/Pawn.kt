package pieces

import board.Board
import board.Position
import chess.ChessMatch
import chess.ChessPiece
import chess.Colour

class Pawn (board: Board, colour: Colour, private val chessMatch: ChessMatch) : ChessPiece(board, colour) {

    override fun possibleMoves(): Array<BooleanArray> {
        val mat = Array(board.rows) { BooleanArray(board.columns) }
        val p = position ?: return mat

        when (colour) {
            Colour.WHITE -> {
                // Above 1
                val p1 = Position(p.row - 1, p.col)
                if (board.positionExists(p1) && !board.thereIsAPiece(p1)) {
                    mat[p1.row][p1.col] = true
                    // Above 2
                    val p2 = Position(p.row - 2, p.col)
                    if (board.positionExists(p2) && !board.thereIsAPiece(p2) && moveCount == 0) {
                        mat[p2.row][p2.col] = true
                    }
                }

                // Diagonals Whites
                val pLeft = Position(p.row - 1, p.col - 1)
                if (board.positionExists(pLeft) && isThereOpponentPiece(pLeft)) mat[pLeft.row][pLeft.col] = true

                val pRight = Position(p.row - 1, p.col + 1)
                if (board.positionExists(pRight) && isThereOpponentPiece(pRight)) mat[pRight.row][pRight.col] = true

                // En Passant

                if(position?.row == 3) {
                    val left = Position(p.row, p.col - 1)
                    if (board.positionExists(left) && isThereOpponentPiece(left) && board.piece(left) == chessMatch.enPassantVulnerable)
                        mat[left.row - 1][left.col] = true
                    val right = Position(p.row, p.col + 1)
                    if (board.positionExists(right) && isThereOpponentPiece(right) && board.piece(right) == chessMatch.enPassantVulnerable)
                        mat[right.row - 1][right.col] = true
                }
            }

            Colour.BLACK -> {
                // Above 1
                val p1 = Position(p.row + 1, p.col)
                if (board.positionExists(p1) && !board.thereIsAPiece(p1)) {
                    mat[p1.row][p1.col] = true
                    // Above 2
                    val p2 = Position(p.row + 2, p.col)
                    if (board.positionExists(p2) && !board.thereIsAPiece(p2) && moveCount == 0) {
                        mat[p2.row][p2.col] = true
                    }
                }

                // Diagonals Blacks
                val pLeft = Position(p.row + 1, p.col - 1)
                if (board.positionExists(pLeft) && isThereOpponentPiece(pLeft)) mat[pLeft.row][pLeft.col] = true

                val pRight = Position(p.row + 1, p.col + 1)
                if (board.positionExists(pRight) && isThereOpponentPiece(pRight)) mat[pRight.row][pRight.col] = true

                // En Passant

                if(position?.row == 4) {
                    val left = Position(p.row, p.col - 1)
                    if (board.positionExists(left) && isThereOpponentPiece(left) && board.piece(left) == chessMatch.enPassantVulnerable)
                        mat[left.row + 1][left.col] = true
                    val right = Position(p.row, p.col + 1)
                    if (board.positionExists(right) && isThereOpponentPiece(right) && board.piece(right) == chessMatch.enPassantVulnerable)
                        mat[right.row + 1][right.col] = true
                }
            }
        }

        return mat
    }

    override fun toString(): String {
        return "P"
    }
}