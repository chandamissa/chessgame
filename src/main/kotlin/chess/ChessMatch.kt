package chess

import board.Board
import board.BoardException
import board.Piece
import board.Position
import pieces.*
import java.security.InvalidParameterException
import kotlin.math.abs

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

    var enPassantVulnerable: ChessPiece? = null
        private set

    var promoted: ChessPiece? = null
        private set

    private val piecesOnTheBoard: MutableList<Piece> = mutableListOf()
    private val capturedPieces: MutableList<Piece> = mutableListOf()

    init {
        initialSetup()
    }

    fun getPieces(): Array<Array<ChessPiece?>> {
        val mat = Array(board.rows) { arrayOfNulls<ChessPiece>(board.columns) }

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

        val movedPiece = board.piece(target) as ChessPiece

        // Special move - promotion
        if (movedPiece is Pawn) {
            if (movedPiece.colour == Colour.WHITE && target.row == 0 ||
                movedPiece.colour == Colour.BLACK && target.row == 7
            ) {
                promoted = board.piece(target) as ChessPiece
                promoted = replacePromotedPiece("Q")
            }
        }

        check = testCheck(opponent(currentPlayer))

        if (testCheckMate(opponent(currentPlayer))) {
            checkMate = true
        } else {
            nextTurn()
        }

        // En Passant
        if (movedPiece is Pawn && Math.abs(source.row - target.row) == 2) {
            enPassantVulnerable = movedPiece
        } else {
            enPassantVulnerable = null
        }

        return capturedPiece as? ChessPiece
    }

    fun replacePromotedPiece(type: String): ChessPiece {
        val p = promoted ?: throw IllegalStateException("There is no piece to be promoted")

        if (type !in listOf("B", "R", "N", "Q")) {
            throw InvalidParameterException("Invalid type for promotion")
        }

        val pos = p.chessPosition?.toPosition() ?: throw IllegalStateException("The piece is not on the board")

        val piece = board.removePiece(pos)
        piecesOnTheBoard.remove(piece)

        val newPiece = newPiece(type, p.colour)
        board.placePiece(newPiece, pos)
        piecesOnTheBoard.add(newPiece)

        return newPiece
    }

    private fun newPiece(type: String, colour: Colour): ChessPiece {
        return when (type) {
            "B" -> Bishop(board, colour)
            "R" -> Rook(board, colour)
            "N" -> Knight(board, colour)
            "Q" -> Queen(board, colour)
            else -> throw InvalidParameterException("Invalid type $type")
        }
    }

    private fun makeMove(source: Position, target: Position): Piece? {
        val piece = board.removePiece(source) ?: throw BoardException("No piece found at source position")

        (piece as? ChessPiece)?.increaseMoveCount()

        var capturedPiece = board.removePiece(target)
        board.placePiece(piece, target)

        if (capturedPiece != null) {
            piecesOnTheBoard.remove(capturedPiece)
            capturedPieces.add(capturedPiece)
        }

        castling(piece, target, source)

        // En Passant
        if (piece is Pawn) {
            if (source.col != target.col && capturedPiece == null) {
                var pawnPosition: Position? = null
                if (piece.colour == Colour.WHITE) {
                    pawnPosition = Position(target.row + 1, target.col)
                } else {
                    pawnPosition = Position(target.row - 1, target.col)
                }
                capturedPiece = board.removePiece(pawnPosition)

                capturedPiece?.let {
                    capturedPieces.add(it)
                    piecesOnTheBoard.remove(it)
                }
            }
        }

        return capturedPiece
    }

    private fun castling(piece: Piece, target: Position, source: Position) {
        // #castling kingside rook
        if (piece is King && target.col == source.col + 2) {
            val sourceR = Position(source.row, source.col + 3)
            val targetR = Position(source.row, source.col + 1)
            val rook = board.removePiece(sourceR) as ChessPiece
            board.placePiece(rook, targetR)
            rook.increaseMoveCount()
        }

        // #castling queenside rook
        if (piece is King && target.col == source.col - 2) {
            val sourceR = Position(source.row, source.col - 4)
            val targetR = Position(source.row, source.col - 1)
            val rook = board.removePiece(sourceR) as ChessPiece
            board.placePiece(rook, targetR)
            rook.increaseMoveCount()
        }
    }

    fun isPositionAttacked(targetPosition: Position, opponentColour: Colour): Boolean {
        val opponentPieces = piecesOnTheBoard
            .filterIsInstance<ChessPiece>()
            .filter { it.colour == opponentColour }

        for (p in opponentPieces) {
            if (p is King) {
                val kPos = p.position ?: continue
                val rowDiff = abs(kPos.row - targetPosition.row)
                val colDiff = abs(kPos.col - targetPosition.col)

                if (rowDiff <= 1 && colDiff <= 1) {
                    return true
                }
            } else {
                val mat = p.possibleMoves()
                if (mat[targetPosition.row][targetPosition.col]) {
                    return true
                }
            }
        }
        return false
    }

    private fun undoCastling(piece: Piece, target: Position, source: Position) {
        // #castling kingside rook
        if (piece is King && target.col == source.col + 2) {
            val sourceR = Position(source.row, source.col + 3)
            val targetR = Position(source.row, source.col + 1)
            val rook = board.removePiece(targetR) as ChessPiece
            board.placePiece(rook, sourceR)
            rook.decreaseMoveCount()
        }

        // #castling queenside rook
        if (piece is King && target.col == source.col - 2) {
            val sourceR = Position(source.row, source.col - 4)
            val targetR = Position(source.row, source.col - 1)
            val rook = board.removePiece(targetR) as ChessPiece
            board.placePiece(rook, sourceR)
            rook.decreaseMoveCount()
        }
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

        undoCastling(piece, target, source)

        if (piece is Pawn) {
            if (source.col != target.col && capturedPiece == enPassantVulnerable) {
                val pawn = board.removePiece(target) as ChessPiece

                var pawnPosition: Position? = null

                if (piece.colour == Colour.WHITE) {
                    pawnPosition = Position(3, target.col)
                } else {
                    pawnPosition = Position(4, target.col)
                }

                board.placePiece(pawn, pawnPosition)

            }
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
            .filterIsInstance<ChessPiece>()
            .filter { it.colour == colour }

        return list.find { it is King } ?: throw IllegalStateException("There is no $colour king on the board")
    }

    private fun testCheck(colour: Colour): Boolean {
        val kingPosition = king(colour).position ?: return false
        return isPositionAttacked(kingPosition, opponent(colour))
    }

    private fun testCheckMate(colour: Colour): Boolean {
        if (!testCheck(colour)) return false

        val list = piecesOnTheBoard
            .filterIsInstance<ChessPiece>()
            .filter { it.colour == colour }
            .sortedByDescending { it is King } // Testa o Rei primeiro por eficiência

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
        placeNewPiece('b', 1, Knight(board, Colour.WHITE))
        placeNewPiece('c', 1, Bishop(board, Colour.WHITE))
        placeNewPiece('d', 1, Queen(board, Colour.WHITE))
        placeNewPiece('e', 1, King(board, Colour.WHITE, this))
        placeNewPiece('f', 1, Bishop(board, Colour.WHITE))
        placeNewPiece('g', 1, Knight(board, Colour.WHITE))
        placeNewPiece('h', 1, Rook(board, Colour.WHITE))

        placeNewPiece('a', 2, Pawn(board, Colour.WHITE, this))
        placeNewPiece('b', 2, Pawn(board, Colour.WHITE, this))
        placeNewPiece('c', 2, Pawn(board, Colour.WHITE, this))
        placeNewPiece('d', 2, Pawn(board, Colour.WHITE, this))
        placeNewPiece('e', 2, Pawn(board, Colour.WHITE, this))
        placeNewPiece('f', 2, Pawn(board, Colour.WHITE, this))
        placeNewPiece('g', 2, Pawn(board, Colour.WHITE, this))
        placeNewPiece('h', 2, Pawn(board, Colour.WHITE, this))

        // --- (BLACK) ---
        placeNewPiece('a', 8, Rook(board, Colour.BLACK))
        placeNewPiece('b', 8, Knight(board, Colour.BLACK))
        placeNewPiece('c', 8, Bishop(board, Colour.BLACK))
        placeNewPiece('d', 8, Queen(board, Colour.BLACK))
        placeNewPiece('e', 8, King(board, Colour.BLACK, this))
        placeNewPiece('f', 8, Bishop(board, Colour.BLACK))
        placeNewPiece('g', 8, Knight(board, Colour.BLACK))
        placeNewPiece('h', 8, Rook(board, Colour.BLACK))

        placeNewPiece('a', 7, Pawn(board, Colour.BLACK, this))
        placeNewPiece('b', 7, Pawn(board, Colour.BLACK, this))
        placeNewPiece('c', 7, Pawn(board, Colour.BLACK, this))
        placeNewPiece('d', 7, Pawn(board, Colour.BLACK, this))
        placeNewPiece('e', 7, Pawn(board, Colour.BLACK, this))
        placeNewPiece('f', 7, Pawn(board, Colour.BLACK, this))
        placeNewPiece('g', 7, Pawn(board, Colour.BLACK, this))
        placeNewPiece('h', 7, Pawn(board, Colour.BLACK, this))
    }
}