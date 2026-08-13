package chess

import board.Board
import board.BoardException
import board.Piece
import board.Position
import pieces.King
import pieces.Rook

class ChessMatch {

    private val board = Board(8, 8)
    var currentPlayer: Colour = Colour.WHITE
        private set
    var turn: Int = 1
        private set

    private val piecesOnTheBoard: MutableList<Piece> = mutableListOf()
    private val capturedPieces: MutableList<Piece> = mutableListOf()


    init {
        board
        turn
        currentPlayer
        initialSetup()
    }

    fun getPieces(): Array<Array<ChessPiece?>> {
        val mat = Array(board.rows) { arrayOfNulls<ChessPiece>(board.columns) } // Matriz 8x8

        for (i in 0 until board.rows) {
            for (j in 0 until board.columns) {
                mat[i][j] = board.piece(i, j) as ChessPiece?
            }
        }

        return mat
    }

    fun possibleMoves(sourcePosition: ChessPosition) : Array<BooleanArray> {
        val position = sourcePosition.toPosition()

        validateSourcePosition(position)

        return board.piece(position)!!.possibleMoves()
    }

    fun performChessMove(sourcePosition: ChessPosition, targetPosition: ChessPosition): Piece? {
        val source = sourcePosition.toPosition()
        val target = targetPosition.toPosition()
        validateSourcePosition(source)
        validateTargetPosition(source, target)
        nextTurn()
        return makeMove(source, target)
    }

    private fun makeMove(source: Position, target: Position): Piece? {
        val piece = board.removePiece(source) ?: throw BoardException("No piece found at source position")

        val capturedPiece = board.removePiece(target)

        board.placePiece(piece, target)

        if (capturedPiece != null) {
            piecesOnTheBoard.remove(capturedPiece)
            capturedPieces.add(capturedPiece)
        }

        return capturedPiece
    }

    private fun validateSourcePosition(position: Position) {
        val piece = board.piece(position) as? ChessPiece
            ?: throw ChessException("There is no piece on source position")

        if (currentPlayer != piece.colour)
            throw ChessException("The chosen piece is not yours")

        if (!piece.isThereAnyPossibleMove())
            throw ChessException("There is no possible moves for the chosen piece")

    }

    private fun validateTargetPosition(source: Position, target: Position) {
        val piece = board.piece(source) ?: throw ChessException("There is no piece on source position")

        if (!piece.possibleMove(target)) {
            throw ChessException("The chosen piece can't move to target position")
        }
    }

    private fun nextTurn() {
        turn++
        currentPlayer = if (currentPlayer == Colour.WHITE) Colour.BLACK else Colour.WHITE
    }

    private fun placeNewPiece(column: Char, row: Int, piece: ChessPiece) {
        board.placePiece(piece, ChessPosition(column, row).toPosition())
        piecesOnTheBoard.add(piece)
    }

    private fun initialSetup() {
        placeNewPiece('c', 1, Rook(board, Colour.WHITE))
        placeNewPiece('c', 2, Rook(board, Colour.WHITE))
        placeNewPiece('d', 2, Rook(board, Colour.WHITE))
        placeNewPiece('e', 2, Rook(board, Colour.WHITE))
        placeNewPiece('e', 1, Rook(board, Colour.WHITE))
        placeNewPiece('d', 1, King(board, Colour.WHITE))

        placeNewPiece('c', 7, Rook(board, Colour.BLACK))
        placeNewPiece('c', 8, Rook(board, Colour.BLACK))
        placeNewPiece('d', 7, Rook(board, Colour.BLACK))
        placeNewPiece('e', 7, Rook(board, Colour.BLACK))
        placeNewPiece('e', 8, Rook(board, Colour.BLACK))
        placeNewPiece('d', 8, King(board, Colour.BLACK))
    }
}