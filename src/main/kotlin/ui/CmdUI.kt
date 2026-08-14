package ui

import chess.*
import java.util.Arrays
import java.util.InputMismatchException
import java.util.stream.Collectors
import kotlin.math.sign

object UI {

    const val ANSI_RESET = "\u001B[0m"
//    const val ANSI_BLACK = "\u001B[30m"
//    const val ANSI_RED = "\u001B[31m"
//    const val ANSI_GREEN = "\u001B[32m"
    const val ANSI_YELLOW = "\u001B[33m"
//    const val ANSI_BLUE = "\u001B[34m"
//    const val ANSI_PURPLE = "\u001B[35m"
//    const val ANSI_CYAN = "\u001B[36m"
    const val ANSI_WHITE = "\u001B[37m"

//    const val ANSI_BLACK_BACKGROUND = "\u001B[40m"
//    const val ANSI_RED_BACKGROUND = "\u001B[41m"
//    const val ANSI_GREEN_BACKGROUND = "\u001B[42m"
//    const val ANSI_YELLOW_BACKGROUND = "\u001B[43m"
    const val ANSI_BLUE_BACKGROUND = "\u001B[44m"
//    const val ANSI_PURPLE_BACKGROUND = "\u001B[45m"
//    const val ANSI_CYAN_BACKGROUND = "\u001B[46m"
//    const val ANSI_WHITE_BACKGROUND = "\u001B[47m"

    // https://stackoverflow.com/questions/46434108/clearing-the-console-in-kotlin
    fun clearScreen() {
        print("\u001b[H\u001b[2J")
        System.out.flush()
    }

    fun readChessPosition(): ChessPosition {
        return try {
            val s = readln()

            val column = s[0]
            val row = s.substring(1).toInt()

            ChessPosition(column, row)

        } catch (_: RuntimeException) {
            throw InputMismatchException("Error reading ChessPosition. Valid values are from a1 to h8.")
        }
    }

    fun printMatch(chessMatch: ChessMatch, captured: List<ChessPiece>) {
        printBoard(chessMatch.getPieces())
        println()
        printCapturedPieces(captured)
        println("\nTurn: ${chessMatch.turn}")

        if (!chessMatch.checkMate) {
            println("Waiting player: ${chessMatch.currentPlayer}")
            if (chessMatch.check) {
                println("\nCHECK!")
            }
        } else {
            println("CHECKMATE!")
            println("Winner: ${chessMatch.currentPlayer}")
        }
    }

    fun printBoard(pieces: Array<Array<ChessPiece?>>) {
        for (i in pieces.indices) {
            print("${8 - i} ")
            for (j in pieces[i].indices) {
                printPiece(pieces[i][j], false)
            }
            println()
        }
        println("  a b c d e f g h")
    }

    fun printBoard(pieces: Array<Array<ChessPiece?>>, possibleMoves: Array<BooleanArray>) {
        for (i in pieces.indices) {
            print("${8 - i} ")
            for (j in pieces[i].indices) {
                printPiece(pieces[i][j], possibleMoves[i][j])
            }
            println()
        }
        println("  a b c d e f g h")
    }

    private fun printPiece(piece: ChessPiece?, background: Boolean) {
        if (background) {
            print(ANSI_BLUE_BACKGROUND)
        }

        if (piece == null) {
            print("-$ANSI_RESET")
        } else {
            if (piece.colour == Colour.WHITE) {
                print("$ANSI_WHITE$piece$ANSI_RESET")
            } else {
                print("$ANSI_YELLOW$piece$ANSI_RESET")
            }
        }
        print(" ")
    }

    private fun printCapturedPieces(captured: List<ChessPiece>) {

        val white = captured.filter { it.colour == Colour.WHITE }
        val black = captured.filter { it.colour == Colour.BLACK }

        println("Captured pieces:")

        println("White: $ANSI_WHITE$white$ANSI_RESET")
        println("Black: $ANSI_YELLOW$black$ANSI_RESET")
    }
}