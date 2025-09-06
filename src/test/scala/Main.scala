object Main {
  def main(args: Array[String]): Unit = {
    val distance = 750.0
    val vitesse = 4.8
    val tempsEnHeures = distance / vitesse
    val jours = (tempsEnHeures / 24).toInt
    val heuresRestantes = tempsEnHeures % 24

    println(s"Exercice 1: Il faut $tempsEnHeures heures soit $jours jours et ${heuresRestantes.formatted("%.1f")} heures")
    val nombreChoisi = 7
    val auCarre = nombreChoisi * nombreChoisi


    val plusDixSept = auCarre + 17
    val reste = plusDixSept % 12

    println(s"Exercice 2: $nombreChoisi² + 17 = $plusDixSept, reste de ÷12 = $reste")


  }
}