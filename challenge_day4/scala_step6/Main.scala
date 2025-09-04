import java.nio.file.{Files, Paths}
import scala.util.Try
import scala.io.Source

object Main {
  def main(args: Array[String]): Unit = {
    // from challenge_day4/scala_step6 -> go up one level to challenge_day4, then into testdata
    val inPath  = Paths.get("..", "testdata", "data6.txt").toString
    val outPath = Paths.get("..", "testdata", "data7.txt").toString

    val lines = Source.fromFile(inPath).getLines().toList
    val outputLines = lines.zipWithIndex.map {
      case (line, 0) => s"$line,Comments"
      case (line, _) =>
        val parts = line.split(",")
        if (parts.length < 9) s"$line,Invalid"
        else {
          val summary    = parts(7)
          val evaluation = Try(parts(8).toFloat).getOrElse(0f)
          val comments = (summary, evaluation) match {
            case ("super", e) if e == 3 => "Excellent"
            case ("super", _)           => "Good but inconsistent"
            case (_, e) if e >= 2       => "Promising"
            case _                      => "Needs Improvement"
          }
          s"$line,$comments"
        }
    }

    Files.write(Paths.get(outPath), outputLines.mkString("\n").getBytes)
  }
}

