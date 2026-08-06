package chandamissa.ui

import Cell
import chandamissa.pieces.*
import chess.ChessPiece
import chess.Colour
import drawCheckerboard
import drawSprite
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

fun getSpriteForPiece(piece: ChessPiece): Cell {
    val spriteRow = if (piece.colour == Colour.WHITE) 0 else 1

    val spriteCol = when (piece) {
        is King -> 0
        is Queen -> 1
        is Rook -> 2
        is Knight -> 3
        is Bishop -> 4
        else -> 5
    }

    return Cell(spriteRow, spriteCol)
}

fun Canvas.drawPieces(pieces: Array<Array<ChessPiece?>>) {
    for (row in pieces.indices) {
        for (col in pieces[row].indices) {

            val piece = pieces[row][col]

            if (piece != null) {

                val sourceSprite = getSpriteForPiece(piece)

                val canvasPosition = Cell(row, col)

                drawSprite(Sprites.PIECES, sourceSprite, canvasPosition)
            }
        }
    }
}