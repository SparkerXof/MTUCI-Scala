package lab4

import scala.concurrent.*
import ExecutionContext.Implicits.global
import scala.util.Success
import scala.util.Failure

object SimpleFuture extends App {
    def sum(x: Int, y: Int): Int = {
      Thread.sleep(1000)
      x + y
    }

    val futureResult: Future[Int] = Future {
      println(s"${Thread.currentThread().getName} | Execution started")
      val res = sum(18, 53)
      println(s"${Thread.currentThread().getName} | Execution completed")
      res
    }

    println(s"${Thread.currentThread().getName} | This is main thread")

    futureResult.onComplete {
      case Success(result) => println(s"${Thread.currentThread().getName} | Execution result: $result")
      case Failure(exception) => println(s"${Thread.currentThread().getName} | Error: $exception") 
    }
}
