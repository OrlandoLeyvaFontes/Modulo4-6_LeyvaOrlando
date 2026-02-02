package Spices

fun main() {
    val turmeric = Curry("hot")
    val box1 = SpiceContainer(turmeric)
    println(box1.label)
    println("Color: ${box1.spice.color}")

    val coriander = Curry("mild")
    val box2 = SpiceContainer(coriander)
    println(box2.label)
}

enum class Color(val rgb: Int) {
    RED(0xFF0000), GREEN(0x00FF00), BLUE(0x0000FF), YELLOW(0xFFFF00);
}

interface Grinder {
    fun grind()
}

interface SpiceColor {
    val color: Color
}

object YellowSpiceColor : SpiceColor {
    override val color = Color.YELLOW
}

sealed class Spice(val name: String, val spiciness: String = "mild", spiceColor: SpiceColor = YellowSpiceColor) : SpiceColor by spiceColor {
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

    abstract fun prepareSpice()
}

class Curry(spiciness: String) : Spice("Curry", spiciness), Grinder {
    override fun prepareSpice() {
        println("Preparing curry...")
    }

    override fun grind() {
        println("Grinding curry into powder")
    }
}

data class SpiceContainer(val spice: Spice) {
    val label: String = spice.name
}