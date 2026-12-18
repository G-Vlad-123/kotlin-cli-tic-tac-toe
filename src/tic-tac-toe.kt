enum class Play(val play: Char) {
    PLAY_X('X'),
    PLAY_0('0'),
}

fun roundPlay(round: Int): Play {
    return if (round % 2 == 0) Play.PLAY_X
    else Play.PLAY_0
}

fun playToSlot(play: Play): Slot {
    return when (play) {
        Play.PLAY_X -> Slot.SLOT_X
        Play.PLAY_0 -> Slot.SLOT_0
    }
}

enum class Slot(val slot: Char) {
    SLOT_X('X'),
    SLOT_0('0'),
    EMPTY('-')
}

data class Triplet<T>(val first: T, val second: T, val third: T) {
    fun all_equal(): Boolean {
        return first == second && second == third
    }
}

data class Pos(val x: Int, val y: Int) {}

class AlreadyPlayedPosition(pos: Pos, play: Play) :
    Exception("Invalid play at slot $pos when ${play.play} is already there")

class Board {
    var board: Array<Array<Slot>> = Array(3) { Array(3) { Slot.EMPTY } }

    fun getSlot(pos: Pos): Slot {
        return board[pos.x][pos.y]
    }

    fun play(pos: Pos, play: Play) {
        when (getSlot(pos)) {
            Slot.EMPTY -> board[pos.x][pos.y] = playToSlot(play)
            Slot.SLOT_X -> throw AlreadyPlayedPosition(pos, Play.PLAY_X)
            Slot.SLOT_0 -> throw AlreadyPlayedPosition(pos, Play.PLAY_0)
        }
    }

    fun getSlots(pos: Triplet<Pos>): Triplet<Slot> {
        return Triplet(getSlot(pos.first), getSlot(pos.second), getSlot(pos.third))
    }

    fun displayMe() {
        println("   A B C")
        for (col in 0..2)
            println(
                " ${col + 1} ${
                    getSlot(Pos(0, col)).slot
                } ${getSlot(Pos(1, col)).slot} ${
                    getSlot(Pos(2, col)).slot
                }"
            )
    }
}

fun main() {
    var board = Board()
    board.displayMe()

    for (round in 1..9) {
        val play = roundPlay(round)
        println("\nIt's ${play.play}'s turn!")
        print("Row (A-C): ")
        var row_read = readln()
        print("Columb (1-3): ")
        var col_read = readln()
        board.displayMe()
    }
}
