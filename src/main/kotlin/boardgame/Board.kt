package chandamissa.boardgame

class Board (
    val rows: Int,
    val columns: Int,
) {
    private val pieces: Array<Array<Piece?>> = Array(rows) { arrayOfNulls(columns) }

    fun piece(row: Int, column: Int): Piece? {
        return pieces[row][column]
    }

    fun piece(position: Position): Piece? {
        return pieces[position.row][position.col]
    }

    fun placePiece(piece: Piece, position: Position) {
        pieces[position.row][position.col] = piece
        piece.position = position
    }
}