enum class Play(val play: Char) {
    X('X'),
    O('0'),
}

fun roundPlay(round: Int): Play {
    return if (round % 2 == 0) Play.O
    else Play.X
}

data class Pos(val x: Int, val y: Int) {}

class AlreadyPlayedPosition(pos: Pos, play: Play) :
    Exception("Invalid play at slot $pos when ${play.play} is already there")

class Board {
    var board: Array<Array<Play?>> = Array(3) { Array(3) { null } }

    fun get(pos: Pos): Play? {
        return board[pos.x][pos.y]
    }

    fun play(pos: Pos, play: Play) {
        when (val old_play = get(pos)) {
            null -> board[pos.x][pos.y] = play
            else -> throw AlreadyPlayedPosition(pos, old_play)
        }
    }

    private data class Triplet<T>(val first: T, val second: T, val third: T) {
        fun valueIfAllEqual(): T? {
            return if (first == second && second == third) first
            else null
        }
    }

    private fun getTriplet(pos: Triplet<Pos>): Triplet<Play?> {
        return Triplet(get(pos.first), get(pos.second), get(pos.third))
    }

    fun getWin(): Play? {
        for (row in 0..2) {
            val win = getTriplet(Triplet(Pos(row, 0), Pos(row, 1), Pos(row, 2))).valueIfAllEqual()
            if (win != null) return win
        }

        for (col in 0..2) {
            val win = getTriplet(Triplet(Pos(0, col), Pos(1, col), Pos(2, col))).valueIfAllEqual()
            if (win != null) return win
        }

        val win = getTriplet(Triplet(Pos(0, 0), Pos(1, 1), Pos(2, 2))).valueIfAllEqual()
        if (win != null) return win

        return getTriplet(Triplet(Pos(0, 2), Pos(1, 1), Pos(2, 0))).valueIfAllEqual()
    }

    fun displayMe() {
        println("   A B C")
        for (col in 0..2)
            println(
                " ${col + 1} ${
                    get(Pos(0, col))?.play ?: '-'
                } ${get(Pos(1, col))?.play ?: '-'} ${
                    get(Pos(2, col))?.play ?: '-'
                }"
            )
    }
}

fun get_input(text: String, allowed: Map<String, Int>): Int {
    while (true) {
        print(text)
        val input = readln()

        if (input.length != 1) {
            println("Please give exactly one character!")
            continue
        }

        val ret = allowed[input]

        if (ret == null) {
            println("The input must be one of ${allowed.keys}")
            continue
        }

        return ret
    }
}

fun main() {
    var board = Board()
    board.displayMe()

    for (round in 1..9) {
        val play = roundPlay(round)
        println("\nIt's ${play.play}'s turn!")

        while (true) {
            val row_read = get_input("Row (A-C): ", mapOf("A" to 0, "a" to 0, "B" to 1, "b" to 1, "C" to 2, "c" to 2))
            val col_read = get_input("Col (1-3): ", mapOf("1" to 0, "2" to 1, "3" to 2))

            try {
                board.play(Pos(row_read, col_read), play)
            } catch (e: AlreadyPlayedPosition) {
                println(e)
                continue
            }

            break
        }

        board.displayMe()

        val win = board.getWin()
        if (win != null) {
            print("Player ${win.play} won!")
            return
        }
    }
}
