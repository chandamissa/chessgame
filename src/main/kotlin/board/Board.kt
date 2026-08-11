package board

class Board(
    val rows: Int,
    val columns: Int,
) {

    init {
        if (rows < 1 || columns < 1) {
            throw BoardException("Error creating board: there must be at least 1 row and 1 column")
        }
    }

    private val pieces: Array<Array<Piece?>> = Array(rows) { arrayOfNulls(columns) }

    fun piece(row: Int, column: Int): Piece? {
        if (!positionExists(row, column)) {
            throw BoardException("Position not on the board")
        }
        return pieces[row][column]
    }

    fun piece(position: Position): Piece? {
        if (!positionExists(position)) {
            throw BoardException("Position not on the board")
        }
        return pieces[position.row][position.col]
    }

    fun placePiece(piece: Piece, position: Position) {
        if (thereIsAPiece(position)) {
            throw BoardException("There is already a piece on $position")
        }
        pieces[position.row][position.col] = piece
        piece.position = position
    }

    fun removePiece(position: Position) : Piece? {
        if (!positionExists(position)) {
            throw BoardException("Position not on the board")
        }
        if (piece(position) == null) return null

        val auxPiece = piece(position)
        auxPiece?.position = null
        pieces[position.row][position.col] = null

        return auxPiece
    }

    fun positionExists(row: Int, column: Int) =
        row in 0..<rows && column >= 0 && column < columns

    fun positionExists(position: Position) = positionExists(position.row, position.col)

    fun thereIsAPiece(position: Position): Boolean {
        if (!positionExists(position)) {
            throw BoardException("Position not on the board")
        }
        return piece(position) != null
    }

}