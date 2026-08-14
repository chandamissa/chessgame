package chess

import board.*
import pieces.*

class ChessMatch {

    private val board = Board(8, 8)

    var currentPlayer: Colour = Colour.WHITE
        private set

    var turn: Int = 1
        private set

    var check: Boolean = false
        private set

    var checkMate: Boolean = false
        private set

    private val piecesOnTheBoard: MutableList<Piece> = mutableListOf()
    private val capturedPieces: MutableList<Piece> = mutableListOf()


    init {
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

    fun possibleMoves(sourcePosition: ChessPosition): Array<BooleanArray> {
        val position = sourcePosition.toPosition()

        validateSourcePosition(position)

        return board.piece(position)!!.possibleMoves()
    }

    fun performChessMove(sourcePosition: ChessPosition, targetPosition: ChessPosition): ChessPiece? {
        val source = sourcePosition.toPosition()
        val target = targetPosition.toPosition()

        validateSourcePosition(source)
        validateTargetPosition(source, target)

        val capturedPiece = makeMove(source, target)

        if (testCheck(currentPlayer)) {
            undoMove(source, target, capturedPiece as? ChessPiece)
            throw ChessException("You can't put yourself in check")
        }

        check = testCheck(opponent(currentPlayer))

        if (testCheckMate(opponent(currentPlayer))) checkMate = true
        else nextTurn()

        return capturedPiece as? ChessPiece
    }

    private fun makeMove(source: Position, target: Position): Piece? {
        val piece = board.removePiece(source) ?: throw BoardException("No piece found at source position")

        (piece as? ChessPiece)?.increaseMoveCount()

        val capturedPiece = board.removePiece(target)

        board.placePiece(piece, target)

        if (capturedPiece != null) {
            piecesOnTheBoard.remove(capturedPiece)
            capturedPieces.add(capturedPiece)
        }

        return capturedPiece
    }

    private fun undoMove(source: Position, target: Position, capturedPiece: Piece?) {
        val piece = board.removePiece(target) ?: throw BoardException("No piece found at position")

        (piece as? ChessPiece)?.decreaseMoveCount()

        board.placePiece(piece, source)

        if (capturedPiece != null) {
            board.placePiece(capturedPiece, target)
            capturedPieces.remove(capturedPiece)
            piecesOnTheBoard.add(capturedPiece)
        }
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

    private fun opponent(colour: Colour) =
        if (colour == Colour.WHITE) Colour.BLACK else Colour.WHITE

    private fun king(colour: Colour): ChessPiece {
        val list = piecesOnTheBoard
            .filterIsInstance<ChessPiece>() // Transforms 'it' in ChessPiece
            .filter { it.colour == colour }

        return list.find { it is King } ?: throw IllegalStateException("There is no $colour king on the board")
    }

    private fun testCheck(colour: Colour): Boolean {
        val kingPosition = king(colour).position ?: return false

        val opponentsPieces = piecesOnTheBoard
            .filterIsInstance<ChessPiece>()
            .filter { it.colour == opponent(colour) }

        return opponentsPieces.any { it.possibleMove(kingPosition) }

    }

    private fun testCheckMate(colour: Colour): Boolean {

        if (!testCheck(colour)) return false

        val list = piecesOnTheBoard
            .filterIsInstance<ChessPiece>()
            .filter { it.colour == colour }
            .sortedByDescending { it is King }

        for (p in list) {
            val mat = p.possibleMoves()
            for (i in 0 until board.rows) {
                for (j in 0 until board.columns) {
                    if (mat[i][j]) {
                        val source = p.position ?: continue
                        val target = Position(i, j)

                        val capturedPiece = makeMove(source, target)

                        val isStillInCheck = testCheck(colour)

                        undoMove(source, target, capturedPiece)

                        if (!isStillInCheck) return false

                    }
                }
            }
        }

        return true
    }

    private fun placeNewPiece(column: Char, row: Int, piece: ChessPiece) {
        board.placePiece(piece, ChessPosition(column, row).toPosition())
        piecesOnTheBoard.add(piece)
    }

    private fun initialSetup() {
        // --- (WHITE) ---
        placeNewPiece('a', 1, Rook(board, Colour.WHITE))
//        placeNewPiece('b', 1, Knight(board, Colour.WHITE))
//        placeNewPiece('c', 1, Bishop(board, Colour.WHITE))
//        placeNewPiece('d', 1, Queen(board, Colour.WHITE))
        placeNewPiece('e', 1, King(board, Colour.WHITE))
//        placeNewPiece('f', 1, Bishop(board, Colour.WHITE))
//        placeNewPiece('g', 1, Knight(board, Colour.WHITE))
        placeNewPiece('h', 1, Rook(board, Colour.WHITE))

        placeNewPiece('a', 2, Pawn(board, Colour.WHITE))
        placeNewPiece('b', 2, Pawn(board, Colour.WHITE))
        placeNewPiece('c', 2, Pawn(board, Colour.WHITE))
        placeNewPiece('d', 2, Pawn(board, Colour.WHITE))
        placeNewPiece('e', 2, Pawn(board, Colour.WHITE))
        placeNewPiece('f', 2, Pawn(board, Colour.WHITE))
        placeNewPiece('g', 2, Pawn(board, Colour.WHITE))
        placeNewPiece('h', 2, Pawn(board, Colour.WHITE))

        // --- (BLACK) ---
        placeNewPiece('a', 8, Rook(board, Colour.BLACK))
//        placeNewPiece('b', 8, Knight(board, Colour.BLACK))
//        placeNewPiece('c', 8, Bishop(board, Colour.BLACK))
//        placeNewPiece('d', 8, Queen(board, Colour.BLACK))
        placeNewPiece('e', 8, King(board, Colour.BLACK))
//        placeNewPiece('f', 8, Bishop(board, Colour.BLACK))
//        placeNewPiece('g', 8, Knight(board, Colour.BLACK))
        placeNewPiece('h', 8, Rook(board, Colour.BLACK))

        placeNewPiece('a', 7, Pawn(board, Colour.BLACK))
        placeNewPiece('b', 7, Pawn(board, Colour.BLACK))
        placeNewPiece('c', 7, Pawn(board, Colour.BLACK))
        placeNewPiece('d', 7, Pawn(board, Colour.BLACK))
        placeNewPiece('e', 7, Pawn(board, Colour.BLACK))
        placeNewPiece('f', 7, Pawn(board, Colour.BLACK))
        placeNewPiece('g', 7, Pawn(board, Colour.BLACK))
        placeNewPiece('h', 7, Pawn(board, Colour.BLACK))
    }
}