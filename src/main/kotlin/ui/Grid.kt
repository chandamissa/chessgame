import pt.isel.canvas.*

const val CELL_SIZE = 64
const val GRID_SIZE = 8
const val BROWN = 0xA37754
const val TAN = 0xF3EBD7

/**
 * Represents a cell in the grid with row and column indices.
 * @property row The row index of the cell.
 * @property col The column index of the cell.
 */
data class Cell(val row: Int, val col: Int)


fun Canvas.drawCheckerboard() {
    for (row in 0 until GRID_SIZE) {
        for (col in 0 until GRID_SIZE) {
            val color = if ((row + col) % 2 == 0) TAN else BROWN
            drawRect(
                col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE, color
            )
        }
    }
}

/**
 * Draws an image at the specified cell position on the canvas.
 * @receiver The canvas on which to draw the image.
 * @param image The image file name to draw.
 * @param pos The cell position where the image should be drawn.
 */
fun Canvas.drawCell(image: String, pos: Cell) {
    drawImage(
        image,
        pos.col * CELL_SIZE,
        pos.row * CELL_SIZE,
        CELL_SIZE,
        CELL_SIZE
    )
}

