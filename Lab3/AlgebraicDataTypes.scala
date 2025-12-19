package lab3

enum NewADT[+T]:
    case Square(x: Double) extends NewADT[Double]
    case Abs(x: Double) extends NewADT[Double]
    case NoOperation extends NewADT[Nothing]
    def run: Double = this match
        case NoOperation => -1.0
        case Abs(x) => {
            if (x < 0) then -x else x
        }
        case Square(x) => x*x
    

object AlgebraicDataTypes extends App {
    val testADT1 = NewADT.Square(5)
    val testADT2 = NewADT.Abs(-3)
    val testADT3 = NewADT.NoOperation

    println(testADT1.run)
    println(testADT2.run)
    println(testADT3.run)
}
