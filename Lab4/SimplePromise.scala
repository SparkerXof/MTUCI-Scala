package lab4

import scala.concurrent.*
import ExecutionContext.Implicits.global
import scala.util.Success
import scala.util.Failure

object SimplePromise extends App {
    val p = Promise[Int]()
    val f = p.future

    val pow = Future {
        println(s"${Thread.currentThread().getName} | Execution started")
        val res: Int = 23 * 32
        p.success(res)
    }
    
    f.onComplete {
      case Success(result) => println(s"${Thread.currentThread().getName} | Execution result: $result")
      case Failure(exception) => println(s"${Thread.currentThread().getName} | Error: $exception") 
    }
}
