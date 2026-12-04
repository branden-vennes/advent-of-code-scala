package aoc.v2

import aoc.v2.years.y26.d01.Day01
import aoc.v2.years.y26.d02.Day02
import aoc.v2.years.y26.d03.Day03
import cats.effect.ExitCode
import cats.effect.IO
import cats.implicits._
import com.monovore.decline.Opts
import com.monovore.decline.effect.CommandIOApp
import fs2.Pipe
import fs2.Stream
import fs2.io.file.Path

object Main extends CommandIOApp(
        name = "Advent of Code V2",
        header = "Run your Advent of Code solutions in CLI.",
        helpFlag = true,
        version = "26.11.29"):

    val args = (
        Opts.argument[String]("year (yy)"),
        Opts.argument[String]("day (dd)")
    ).tupled

    /** Defines the root directory containing input files for AoC.
      */
    val rootInputDir = Path("./input")

    /** Prints each solution in the stream.
      */
    val printSolutions: Pipe[IO, Solution, Unit] = solutions =>
        solutions
            .evalTap: solution =>
                solution.compileHash.flatMap(hash =>
                    IO.println(show"For input with hash '$hash':")) >>
                    solution.compileAnswer.flatMap(IO.println)
            .void

    /** Compiles and prints the given stream of "problems" (aka a stream of
      * solutions).
      */
    def compileProblem(problem: Stream[IO, Solution]): IO[Unit] =
        problem.through(printSolutions).compile.drain

    /** Placeholder for 2026 day 01! TBD!
      */
    val day2601 =
        Stream.emit(rootInputDir / "26" / "01.txt").through(Day01.solve)

    val day2602 =
        Stream.emit(rootInputDir / "26" / "02.txt").through(Day02.solve)

    val day2603 =
        Stream.emit(rootInputDir / "26" / "03.txt").through(Day03.solve)

    override def main: Opts[IO[ExitCode]] =
        args
            .map: (year, day) =>
                IO.println(s"Running $year$day") >>
                    ((year, day) match
                    case ("26", "01") => compileProblem(day2601)
                    case ("26", "02") => compileProblem(day2602)
                    case ("26", "03") => compileProblem(day2603)
                    case _            => IO.println("Unknown year/day combo."))
            .map(_.as(ExitCode.Success))
