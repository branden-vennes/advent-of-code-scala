package aoc.v2.years.y26.d02

import aoc.v2.Input
import aoc.v2.ParsingException
import aoc.v2.Solution
import cats.effect.IO
import cats.implicits._
import cats.parse.Rfc5234.lf
import fs2.Pipe
import fs2.Stream
import fs2.io.file.Path

object Day02:

    /** Creates pairs based on each neighbor in the given list. For example, the
      * list 1, 2, 3, 4 would return (1, 2), (2, 3), (3, 4).
      */
    def pairs[A](values: List[A]): IO[List[(A, A)]] =
        (List.empty[(A, A)], values).tailRecM:
            case (pairs, first :: second :: tail) =>
                IO(
                    (
                        pairs.appended((first, second)),
                        second :: tail
                    ).asLeft[List[(A, A)]])
            case (pairs, _) => IO(pairs.asRight)

    /** Counts the total number of steps the robot will take while following the
      * program.
      */
    def countSteps(program: Program): IO[Int] =
        for
            head = program.waypoints.head
            steps <-
                pairs(program.waypoints.toList).map((Waypoint.R, head) :: _)
            total <- Stream.evalSeq(IO(steps.toSeq))
                .map: (first, second) =>
                    Waypoint.stepsBetween(first, second)
                .compile
                .foldMonoid
        yield total

    /** Counts the maximum number of steps the robot could take if the steps
      * were re-organized.
      */
    def maximizeSteps(program: Program): IO[Int] =
        (
            Waypoint.R,
            List.empty[(Waypoint, Int)],
            program.waypoints.toList
        ).tailRecM:
            case (_, steps, Nil)              => IO(steps.map(_._2).sum.asRight)
            case (location, steps, remaining) =>
                val sorted = remaining
                    // This is super un-optimized, but that's ok!
                    // Like we will be re-generating step counts several times.  But the math is cheap, so it's way
                    // too convenient to to do it this way.
                    .map(end => end -> Waypoint.stepsBetween(location, end))
                    .sortBy(-_._2)
                val nextLocation = sorted.head._1

                IO(
                    // We will continue stepping through the remaining waypoints until there are none left.
                    (
                        nextLocation,
                        steps.appended(sorted.head),
                        sorted.tail.map(_._1)
                    ).asLeft[Int]
                )

    def solve: Pipe[IO, Path, Solution] = inputs =>
        inputs
            .through(Input.read)
            .evalMap: input =>
                for
                    inputContents <- input.compileContents
                    program <- (Program.parser <* lf <* lf)
                        .parseAll(inputContents)
                        .leftMap(ParsingException(_))
                        .liftTo[IO]
                    total <- countSteps(program)
                    maximized <- maximizeSteps(program)
                yield Solution(
                    input.hash,
                    Stream.emits(Seq(
                        s"total steps as ordered: $total",
                        "\n",
                        s"total steps maximized: $maximized")))
