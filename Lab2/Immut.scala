package lab2

import scala.collection._

object Immut extends App {
  var immutMap = immutable.Map("name" -> "John")
  var mutMap = mutable.Map("name" -> "Sergey")

  immutMap = immutMap + ("age" -> "23")
  mutMap += ("age" -> "41")

  println(immutMap)
  println(mutMap)
}
