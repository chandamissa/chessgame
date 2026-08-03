package chandamissa

import chandamissa.ui.*
import pt.isel.canvas.*

fun main() {
    onStart {
        val canvas = Canvas(CANVAS_SIZE, CANVAS_SIZE, BLACK)
        canvas.printBoard()
    }
}