package lab2

import scala.collection.immutable

object Colls extends App {
  var theList: List[Int] = List(54, 23, 16)
  var theMap = Map(
    "name" -> "Alex",
    "country" -> "Germany",
    "age" -> "25"
  )
  var theSet: Set[Int] = Set(5, 3, 8, 0)
  var theSeq: Seq[Int] = Seq(43, 763, 12, 8)

  theList = 23 :: theList
  theMap = theMap + ("city" -> "Hamburg")
  theSet = theSet + 3
  theSet = theSet + 9

  for (num <- theList) {
    println(num)
  }
  println(theMap.get("country"))
  println(theMap.get("name"))
  println(theMap.get("city"))

  println(theSet)
  println(theSet.contains(5))

  println(theSeq)
  println(theSeq.apply(1))
  println(theSeq.length)
}
