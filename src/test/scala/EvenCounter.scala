object EvenCounter {
  def main(args: Array[String]): Unit = {
    val listeFirst = List(3, 12, 16, 32, 54, 5, 23, 87, 98, 52, 99, 24)

    def compterElementsPairs(list: List[Int]): Int = {
      list.count(_ % 2 == 0)
    }

    val result = compterElementsPairs(listeFirst)
    println(s"Nombre d'éléments pairs : $result")

  }
}
