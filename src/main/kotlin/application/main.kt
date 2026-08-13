package application

import board.BoardException
import chess.ChessException
import chess.ChessMatch
import ui.UI
import ui.UI.printBoard
import java.util.InputMismatchException

fun main() {
    val chessMatch = ChessMatch()

    while (true) {
        try {
            UI.clearScreen()

            printBoard(chessMatch.getPieces())

            print("\nSource: ")
            val source = UI.readChessPosition()

            val possibleMoves = chessMatch.possibleMoves(source)
            UI.clearScreen()
            printBoard(chessMatch.getPieces(), possibleMoves)

            print("\nTarget: ")
            val target = UI.readChessPosition()

            println()

            val capturedPiece = chessMatch.performChessMove(source, target)

        } catch (e: ChessException) {
            println("\nError: ${e.message}")
            println("Press Enter to try again...")
            readln()
        } catch (e: BoardException) {
            println("\nError: ${e.message}")
            println("Press Enter to try again...")
            readln()
        } catch (e: InputMismatchException) {
            println("\nError: ${e.message}")
            println("Press Enter to try again...")
            readln()
        } catch (e: RuntimeException) {
            println("\nUnexpected Error: ${e.message}")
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