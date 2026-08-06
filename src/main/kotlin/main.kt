import chess.ChessMatch
import pt.isel.canvas.BLACK
import pt.isel.canvas.Canvas
import pt.isel.canvas.onStart
import ui.CANVAS_SIZE
import ui.UI.printBoard
import ui.drawPieces
import ui.printBoard

fun main() {
    val chessMatch = ChessMatch()
    printBoard(chessMatch.getPieces())

    onStart {
        val canvas = Canvas(CANVAS_SIZE, CANVAS_SIZE, BLACK)
        canvas.printBoard()
        canvas.drawPieces(chessMatch.getPieces())
    }

}