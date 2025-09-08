object Anagramme {
  def main(args: Array[String]): Unit = {
    val testCases = List(
      ("Admise", "Samedi"), ("Avenir", "Navire"), ("Balise", "Blaise"),
      ("Cancer", "Cancre"), ("Centre", "Récent"), ("Cigare", "Cirage"),
      ("Direct", "Crédit"), ("Équipe", "Piquée"), ("Égerie", "Érigée"),
      ("Granit", "Gratin"), ("Limace", "Malice"), ("Ménage", "Manège"),
      ("Orange", "Organe")
    )

    val multiCases = List(
      List("Dragee", "Gardee", "Gradee"),
      List("Entite", "Teinte", "Tetine"),
      List("Gerard", "Regard", "Garder")
    )

    testCases.foreach { case (w1, w2) =>
      println(f"${w1}%-8s / ${w2}%-8s → ${sontAnagrammes(w1, w2)}")
    }

    multiCases.zipWithIndex.foreach { case (groupe, idx) =>
      println(s"Groupe ${idx + 1}: ${groupe.mkString(" / ")}")
      val resultats = groupe.combinations(2).map(pair => sontAnagrammes(pair(0), pair(1))).toSet
      println(s"Résultat: ${if (resultats == Set(true)) "✓ Tous anagrammes" else "✗ Partiellement anagrammes"}")
      println()
    }
  }

  def sontAnagrammes(mot1: String, mot2: String): Boolean = {
    normaliser(mot1).sorted == normaliser(mot2).sorted
  }

  private def normaliser(texte: String): String = {
    texte.toLowerCase.filter(_.isLetter)
  }

}
