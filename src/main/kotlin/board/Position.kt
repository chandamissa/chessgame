package board

data class Position(
    val row: Int,
    val col: Int,


) {
    override fun toString(): String {
        return "Position($row, $col)"
    }
}

