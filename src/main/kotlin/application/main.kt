package application

import chess.ChessMatch
import ui.UI
import ui.UI.printBoard

fun main() {
    val chessMatch = ChessMatch()

    while (true) {
        try {
            printBoard(chessMatch.getPieces())
            println()

            print("Source: ")
            val source = UI.readChessPosition()

            print("Target: ")
            val target = UI.readChessPosition()

            val capturedPiece = chessMatch.performChessMove(source, target)

        } catch (e: RuntimeException) {
            println("\nErro: ${e.message}")
            println("Press Enter to try again...")
            readln()
        }
    }

//    onStart {
//        val canvas = Canvas(CANVAS_SIZE, CANVAS_SIZE, BLACK)
//        canvas.printBoard()
//        canvas.drawPieces(chessMatch.getPieces())
//    }

}