package lab2

import scala.collection.immutable.List

object CollMethods extends App {
    val strList: List[String] = List("Michael", "John", "Emma", "Edward")
    val intList: List[Int] = List(8, 23, 6, 75)

    println(strList.map(_ + "Yup"))
    println(intList.map(_ + 100))

    println(strList.filter(_.length < 6))
    println(intList.filter(_ > 10))

    println(strList.reduce(_ + _))
    println(intList.reduce(_ * _))
}
