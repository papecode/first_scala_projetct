object TestTuple {
  def main(args: Array[String]): Unit = {
    val moi = ("John", "Doe", 178, "Masculin")

    val taillePersonne = moi._3
    println(taillePersonne)

    val presentation = s"Je suis ${moi._1} ${moi._2}, j'ai une taille de $taillePersonne et de sexe ${moi._4}."

    println(presentation)

  }
}
