package board

data class Position(
    var row: Int,
    var col: Int,

    ) {

    override fun toString(): String {
        return "Position($row, $col)"
    }
}

