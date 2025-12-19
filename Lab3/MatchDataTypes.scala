package lab3

object MatchDataTypes extends App {
    def handleAnyType[T](value: T): String = {
        value match {
            case s: String => s"$s$s"
            case i: Int => {
                val sqr = i*i
                s"$sqr"
            }
            case d: Double => s"It just double $d"
            case _ => "Unknown type"
        }
    }

    println(handleAnyType("Welcome"))
    println(handleAnyType(12))
    println(handleAnyType(18.05))
    println(handleAnyType(false))
}
