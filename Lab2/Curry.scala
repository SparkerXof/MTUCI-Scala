package lab2

import scala.collection.immutable

object Curry extends App {
  def pow(a: Int) = (b: Int) => a * b

  val num = pow(34)
  println(num(8))

  println(pow(5)(82))
}
