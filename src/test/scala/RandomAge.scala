import scala.util.Random
object RandomAge {
  def main(args: Array[String]): Unit = {

    def randomAge(): Int = {
      val r = scala.util.Random
      r.nextInt(100)
    }

    val mon_age = randomAge()

    if (mon_age < 9) {
      println(s"$mon_age ans - Tu es un enfant")
    } else if (mon_age >= 10 && mon_age <= 18) {
      println(s"$mon_age ans - Tu es un adolescent")
    } else if (mon_age > 18 && mon_age <= 60) {
      println(s"$mon_age ans - Tu es un adulte")
    } else if (mon_age > 60) {
      println(s"$mon_age ans - Tu es un papi")
    }
  }
}
