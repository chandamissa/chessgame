package ui

import Cell
import chandamissa.pieces.*
import chess.ChessPiece
import chess.Colour
import drawCheckerboard
import drawSprite
import pieces.*
import pt.isel.canvas.*

const val CANVAS_SIZE = 512

// Desenha o fundo do tabuleiro
fun Canvas.printBoard() = drawCheckerboard()

// Mapeia a peça lógica para a coordenada da imagem
fun getSpriteForPiece(piece: ChessPiece): Cell {
    val spriteRow = if (piece.colour == Colour.WHITE) 0 else 1

    val spriteCol = when (piece) {
        is King -> 0
        is Queen -> 1
        is Rook -> 2
        is Knight -> 3
        is Bishop -> 4
        else -> 5 // Peão
    }
    return Cell(spriteRow, spriteCol)
}

// Percorre a matriz e desenha as imagens no Canvas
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