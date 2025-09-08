object WeekDayProcessor {
  def main(args: Array[String]): Unit = {
    val weekDay = Map(1 -> "lundi", 2 -> "mardi", 3 -> "mercredi", 4 -> "jeudi", 5 -> "vendredi", 6 -> "samedi", 7 -> "dimanche")

    val weekDayKeys = weekDay.keys

    val weekDayKeys1 = weekDayKeys.toList

    val weekDayKeys2 = weekDayKeys1.filter(_ % 2 == 0)

    for ((clef, valeur) <- weekDay) {
      println(s"La clef $clef a pour valeur $valeur")
    }

    val weekDayVals = weekDay.values

    println("Les jours de la semaine sont Lundi, Mardi, Mercredi, Jeudi, Vendredi, Samedi, Dimanche.")
  }
}