object FisrtList {
  def main(args: Array[String]): Unit = {
    val listeInitiale = List("pomme", "banane", "goyave", "banane", "kaki", "pamplemousse")

    var Fruits = listeInitiale
    println(s"1. Liste créée: ${Fruits.mkString(", ")}")

    println(s"2. 1er élément: ${Fruits(0)}, 3e élément: ${Fruits(2)}")

    val Fruits_1 = "ananas" :: (Fruits :+ "pastèque")
    println(s"3. Après ajout ananas au début et pastèque à la fin: ${Fruits_1.mkString(", ")}")

    val tailleFruits1 = Fruits_1.length
    println(s"4. Nouvelle taille de Fruits_1: $tailleFruits1")

    val contientGoyave = Fruits_1.contains("goyave")
    println(s"5. Goyave fait partie de Fruits_1: $contientGoyave")

    val nombreBananes = Fruits_1.count(_ == "banane")
    println(s"6. Nombre de fois que 'banane' apparaît: $nombreBananes")

    val Fruits_sorted = Fruits_1.sorted
    println(s"7. Fruits_sorted (trié): ${Fruits_sorted.mkString(", ")}")

    val Fruits_small = Fruits_sorted.filter(_.length <= 5)
    println(s"8. Fruits_small (≤5 caractères): ${Fruits_small.mkString(", ")}")

    println(s"9. Fruits_small affiché: ${Fruits_small.mkString(", ")}")

  }
}
