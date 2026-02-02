class Spice(val name: String, val spiciness: String = "mild") {

    val heat: Int
        get() = when (spiciness) {
            "mild" -> 5
            "medium" -> 7
            "hot" -> 10
            else -> 0
        }

    init {
        println("Spice created: name=$name, spiciness=$spiciness, heat=$heat")
    }
}

fun makeSalt() = Spice("salt")

fun main() {
    val spices = listOf(
        Spice("curry", "mild"),
        Spice("pepper", "hot"),
        Spice("cayenne", "hot"),
        Spice("ginger", "medium"),
        Spice("paprika", "mild"),
        makeSalt()
    )

    println("\nEspecias picantes (heat >= 7):")
    val hotSpices = spices.filter { it.heat >= 7 }
    hotSpices.forEach { println("${it.name} - heat: ${it.heat}") }

    println("\nEspecias poco picantes (heat < 7):")
    val mildSpices = spices.filter { it.heat < 7 }
    mildSpices.forEach { println("${it.name} - heat: ${it.heat}") }
}