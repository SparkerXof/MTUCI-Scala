package lab3

object PolymorphicFunction extends App {

    def findFirst[A](xs: List[A], c: A => Boolean): Option[A] = {
        xs match {
            case Nil => None
            case head :: tail => if (c(head)) then Some(head) else findFirst(tail, c)
        }
    }
    val strs = List("apple", "kiwi", "grape")
    val ints = List(5, 10, 21)
    val doubles = List(6.2, 50.9, 12.5)

    println(findFirst(strs, (x: String) => x.length() < 5))
    println(findFirst(ints, (x: Int) => x % 3 == 0))
    println(findFirst(doubles, (x: Double) => x < 10))
}
