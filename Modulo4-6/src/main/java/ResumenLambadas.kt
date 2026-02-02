fun main() {
    val game = Game()

    while (true) {
        print("Enter a direction: n/s/e/w: ")
        game.makeMove(readLine())
    }
}

enum class Directions {
    NORTH, SOUTH, EAST, WEST, START, END
}

class Game {
    var path = mutableListOf(Directions.START)

    val north = {
        path.add(Directions.NORTH)
    }

    val south = {
        path.add(Directions.SOUTH)
    }

    val east = {
        path.add(Directions.EAST)
    }

    val west = {
        path.add(Directions.WEST)
    }

    val end = {
        path.add(Directions.END)
        println("Game Over: $path")
        path.clear()
        false
    }

    fun move(where: () -> Boolean) {
        where()
    }

    fun makeMove(direction: String?) {
        when (direction) {
            "n" -> move { north(); true }
            "s" -> move { south(); true }
            "e" -> move { east(); true }
            "w" -> move { west(); true }
            else -> move(end)
        }
    }
}