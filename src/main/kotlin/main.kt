package chandamissa

import chandamissa.boardgame.Board
import chandamissa.chess.ChessMatch
import chandamissa.ui.*
import pt.isel.canvas.*

fun main() {
    val chessMatch = ChessMatch()
    printBoard(chessMatch.getPieces())
    onStart {
        val canvas = Canvas(CANVAS_SIZE, CANVAS_SIZE, BLACK)
        canvas.printBoard()
    }
}