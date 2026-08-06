package chandamissa

import chess.ChessMatch
import chandamissa.ui.*
import pt.isel.canvas.*

fun main() {
    val chessMatch = ChessMatch()
    printBoard(chessMatch.getPieces())

    onStart {
        val canvas = Canvas(CANVAS_SIZE, CANVAS_SIZE, BLACK)
        canvas.printBoard()
        canvas.drawPieces(chessMatch.getPieces())
    }

}