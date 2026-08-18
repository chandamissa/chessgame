package application

import board.BoardException
import chess.ChessException
import chess.ChessMatch
import chess.ChessPiece
import ui.UI
import ui.UI.printBoard
import java.util.*

fun main() {
    val chessMatch = ChessMatch()
    val captured = mutableListOf<ChessPiece>()

//    onStart {
//        val canvas = Canvas(CANVAS_SIZE, CANVAS_SIZE, BLACK)
//        canvas.printBoard()
//        canvas.drawPieces(chessMatch.getPieces())
//    }

    while (!chessMatch.checkMate) {
        try {
            UI.clearScreen()

            UI.printMatch(chessMatch, captured)

            print("\nSource: ")
            val source = UI.readChessPosition()

            val possibleMoves = chessMatch.possibleMoves(source)
            UI.clearScreen()
            printBoard(chessMatch.getPieces(), possibleMoves)

            print("\nTarget: ")
            val target = UI.readChessPosition()

            println()

            val capturedPiece = chessMatch.performChessMove(source, target)

            if (capturedPiece != null) {
                captured.add(capturedPiece)
            }

            if (chessMatch.promoted != null) {
                print("Enter piece for promotion (B/N/R/Q): ")
                val type = readln()
                chessMatch.replacePromotedPiece(type)
            }
            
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
    UI.clearScreen()
    UI.printMatch(chessMatch, captured)
}