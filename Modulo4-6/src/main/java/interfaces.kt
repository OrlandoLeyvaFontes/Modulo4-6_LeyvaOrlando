// package Spices

//fun main() {
//val curry = Curry("hot")
//println("Spice: ${curry.name}, Color: ${curry.color}, Spiciness: ${curry.spiciness}")
//curry.prepareSpice()
//curry.grind()
//}

//
//interface Grinder {
    //
  //  fun grind()
//}

//
//interface SpiceColor {
    //
  //  val color: String
//}

//
//object YellowSpiceColor : SpiceColor {
    //
  //  override val color = "yellow"
//}

//
//abstract class Spice(
    //
  //  val name: String,
    //
    //val spiciness: String = "mild",
    //
    //spiceColor: SpiceColor = YellowSpiceColor
//) : SpiceColor by spiceColor {

    //
  //  val heat: Int
        //
   //     get() = when (spiciness) {
            //
     //       "mild" -> 5
            //
       //     "medium" -> 7
            //
         //   "hot" -> 10
            //
           // else -> 0
        //}

    //
  //  init {
        //
    //    println("Spice created: name=$name, spiciness=$spiciness, heat=$heat")
    //}

    //
    //abstract fun prepareSpice()
//}

//
//class Curry(spiciness: String) : Spice("Curry", spiciness), Grinder {

    //
  //  override fun prepareSpice() {
        //
     //   println("Preparing curry...")
    //}

    //
   // override fun grind() {
        //
     //   println("Grinding curry into powder")
    //}
//}
