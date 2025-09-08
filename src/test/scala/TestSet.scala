object TestSet {
  def main(args: Array[String]): Unit = {


    val vocabulaireTech = Set("I", "am", "trained", "to", "be", "a", "data", "engineer")
    println("Ensemble technologique créé:")
    afficherCollection(vocabulaireTech)

    val motsAvecVoyelle = vocabulaireTech.filter(detecterCaractere(_, 'a'))
    println("Mots contenant le caractère 'a':")
    afficherCollection(motsAvecVoyelle)

    val dimensionsTextuelles = vocabulaireTech.map(calculerLongueur)
    println("Métamorphose en dimensions:")
    afficherCollection(dimensionsTextuelles)

    val valeursEquilibrees = dimensionsTextuelles.filter(estNombrePair)
    println("Valeurs équilibrées (paires):")
    afficherCollection(valeursEquilibrees)

    val resultatFinal = valeursEquilibrees.fold(0)(additionner)
    println(" Accumulation finale:")
    println(" Total agrégé: " + resultatFinal)

    println()

    println("Volume initial: " + vocabulaireTech.size + " termes")
    println("Termes filtrés: " + motsAvecVoyelle.size + " occurrences")
    println("Dimensions extraites: " + dimensionsTextuelles.mkString("[", ", ", "]"))
    println("Valeurs retenues: " + valeursEquilibrees.mkString("[", ", ", "]"))
    println("Somme calculée: " + resultatFinal)
  }

  def detecterCaractere(texte: String, cible: Char): Boolean = {
    texte.indexOf(cible) >= 0
  }

  def calculerLongueur(element: String): Int = {
    element.size
  }

  def estNombrePair(valeur: Int): Boolean = {
    valeur % 2 == 0
  }

  def additionner(acc: Int, valeur: Int): Int = {
    acc + valeur
  }

  def afficherCollection[T](collection: Set[T]): Unit = {
    println("   → " + collection.mkString("{", " | ", "}"))
    println()
  }
}
