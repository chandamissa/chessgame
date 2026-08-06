package chandamissa.ui

import chandamissa.chess.ChessPiece
import drawCheckerboard
import pt.isel.canvas.*

const val CANVAS_SIZE = 512

fun Canvas.printBoard() = drawCheckerboard()

fun printBoard(pieces: Array<Array<ChessPiece?>>) {
    // Percorre linhas
    for (i in pieces.indices) {
        print("${8 - i} ")

        // Percorre colunas
        for (j in pieces[i].indices) {
            printPiece(pieces[i][j]) // Imprime peça (ou vazio)
        }
        println()
    }
    println("  a b c d e f g h") // Imprime as letras das colunas no fundo
}

private fun printPiece(piece: ChessPiece?) {
    if (piece == null) print("-")
    else  {
        print(piece)

    }
    print(" ")
}