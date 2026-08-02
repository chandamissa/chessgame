package chandamissa.boardgame

abstract class Piece(protected val board: Board) {
    protected var position: Position? = null

    // Função abstrata
    abstract fun possibleMoves(): Array<BooleanArray>

    fun possibleMove(position: Position): Boolean {
        val movesMap = possibleMoves()
        return movesMap[position.row][position.col]
    }

    fun isThereAnyPossibleMove(): Boolean {
        val map = possibleMoves()

        for (i in 0 until map.size) {
            for (j in 0 until map[i].size) {
                if (map[i][j]) { // 'true'?
                    return true
                }
            }
        }
        return false
    }

}