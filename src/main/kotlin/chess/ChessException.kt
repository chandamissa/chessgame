package chess

import board.BoardException

class ChessException(
    msg: String,
) : BoardException(msg)