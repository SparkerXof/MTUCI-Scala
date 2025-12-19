package lab3

object PatternMatching extends App {
    sealed trait Product
    case class Book(title: String, pages: Int) extends Product
    case class Pen(gel: Boolean) extends Product
    case class Paper(lists: Int) extends Product
    
    def showInfo(product: Product): String = {
        product match {
            case Book(title, pages) =>
                s"This is book titled \"$title\" with $pages pages."
            case Pen(gel) => {
                if (gel) {
                    s"This is gel pen."
                } else {
                    s"This is ball pen."
                }
            }
            case Paper(lists) =>
                s"This is Paper block with $lists lists."
        }
    }

    val crimeAndPunishment = Book("Crime and Punshment", 680)
    val gelPen = Pen(true)
    val ballPen = Pen(false)
    
    println(showInfo(crimeAndPunishment))
    println(showInfo(gelPen))
    println(showInfo(ballPen))
}
