class SimpleSpice {
    val name: String = "curry"
    val spiciness: String = "mild"

    val heat: Int
        get() = when (spiciness) {
            "mild" -> 5
            "medium" -> 7
            "hot" -> 10
            else -> 0
        }
}

fun main() {
    val spice = SimpleSpice()

    println("Nombre: ${spice.name}")
    println("Heat: ${spice.heat}")
}