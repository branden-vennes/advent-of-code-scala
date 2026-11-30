package aoc.v2

import aoc.v2.years.y26.d01.Day01
import cats.effect.ExitCode
import cats.effect.IO
import cats.implicits._
import com.monovore.decline.Opts
import com.monovore.decline.effect.CommandIOApp
import fs2.io.file.Path

object Main extends CommandIOApp(
        name = "Advent of Code V2",
        header = "Run your Advent of Code solutions in CLI.",
        helpFlag = true,
        version = "26.11.29"):

    val rootInputDir = Path("./input")

    override def main: Opts[IO[ExitCode]] =
        (
            Opts.argument[String]("year (yy)"),
            Opts.argument[String]("day (dd)")
        ).mapN: (year, day) =>
            IO.println(s"Running $year$day") >>
                ((year, day) match
                case ("26", "01") => Day01.solve(rootInputDir / "26" / "01.txt")
                case _            => IO.println("Unknown year/day combo."))
        .map(_.as(ExitCode.Success))
