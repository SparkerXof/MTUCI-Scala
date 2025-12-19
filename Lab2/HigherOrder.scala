package lab2

import scala.collection.immutable.List

object HigherOrder extends App {
    def customMap(nums: List[Int], func: Int => Int): List[Int] = {
        nums.map(func)
    }
    def square(num: Int): Int = {
        num * num
    }
    val theList: List[Int] = List(50, 30, 26, 19)

    println(theList)
    println(customMap(theList, square))
}
