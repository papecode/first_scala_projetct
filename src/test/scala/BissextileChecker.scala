object BissextileChecker {
  def main(args: Array[String]): Unit = {
    for (annee <- 1900 to 2030) {
      if (estBissextile(annee)) {
        println(s"$annee est bissextile")
      }
    }

    def estBissextile(annee : Int) : Boolean = {
      (annee % 4 == 0) && (annee % 100 != 0 || annee % 400 ==0)
    }

  }
}
