object SecondTest {
  def main(args: Array[String]): Unit = {

    var Fruits = Array("Pomme", "Banane", "Poissons", "Mangue")
    println(s"1. Tableau initial: ${Fruits.mkString(", ")}")

    Fruits = Fruits.filter(_ != "Poissons")
    println(s"2. Après suppression de 'Poissons': ${Fruits.mkString(", ")}")

    Fruits = Fruits ++ Array("Orange", "Papaye")
    println(s"3. Après ajout de 'Orange' et 'Papaye': ${Fruits.mkString(", ")}")

    val taille = Fruits.length
    println(s"4. Nouvelle taille du tableau: $taille")

    val indexMangue = Fruits.indexOf("Mangue")
    println(s"5. Index de 'Mangue': $indexMangue")

    println("\nTableau final avec indices:")
    Fruits.zipWithIndex.foreach { case (fruit, index) =>
      println(s"Index $index: $fruit")
    }
  }
}
