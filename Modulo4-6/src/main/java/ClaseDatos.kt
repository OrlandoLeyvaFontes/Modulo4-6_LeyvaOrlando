//package Spices

//fun main() {
    //val turmeric = Curry("hot")
    //val box1 = SpiceContainer(turmeric)
    //println(box1.label)

    //val coriander = Curry("mild")
    //val box2 = SpiceContainer(coriander)
  //  println(box2.label)
//}

//interface Grinder {
  //  fun grind()
//}

//interface SpiceColor {
  //  val color: String
//}

//object YellowSpiceColor : SpiceColor {
  //  override val color = "yellow"
//}

//abstract class Spice(val name: String, val spiciness: String = "mild", spiceColor: SpiceColor = YellowSpiceColor) : SpiceColor by spiceColor {
    //val heat: Int
        //get() = when (spiciness) {
            //"mild" -> 5
            //"medium" -> 7
          //  "hot" -> 10
        //    else -> 0
      //  }

    //init {
      //  println("Spice created: name=$name, spiciness=$spiciness, heat=$heat")
    //}

  //  abstract fun prepareSpice()
//}

//class Curry(spiciness: String) : Spice("Curry", spiciness), Grinder {
    //override fun prepareSpice() {
      //  println("Preparing curry...")
    //}

    //override fun grind() {
    //    println("Grinding curry into powder")
  //  }
//}

//data class SpiceContainer(val spice: Spice) {
 //   val label: String = spice.name
//}