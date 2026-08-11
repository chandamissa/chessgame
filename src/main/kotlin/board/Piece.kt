package board

abstract class Piece(protected val board: Board) {
    var position: Position? = null

    abstract fun possibleMoves(): Array<BooleanArray>

    fun possibleMove(position: Position): Boolean {
        return possibleMoves()[position.row][position.col]
    }

    fun isThereAnyPossibleMove(): Boolean {
        val map = possibleMoves()

        for (i in 0 until map.size) {
            for (j in 0 until map[i].size) {
                if (map[i][j]) {
                    return true
                }
            }
        }
        return false
    }

}