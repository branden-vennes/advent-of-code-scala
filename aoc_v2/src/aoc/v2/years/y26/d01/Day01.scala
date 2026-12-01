package aoc.v2.years.y26.d01

import aoc.v2.Input
import aoc.v2.Parsers
import aoc.v2.ParsingException
import aoc.v2.Solution
import cats.effect.IO
import cats.implicits._
import cats.parse.Parser0
import cats.parse.Rfc5234.lf
import fs2.Pipe
import fs2.Stream
import fs2.io.file.Path

object Day01:
    val inputParser: Parser0[List[ThingID]] =
        Parsers.newlineSeparated(ThingID.parse) <* lf

    def parse(input: String): IO[List[ThingID]] =
        inputParser.parseAll(input).leftMap(error =>
            ParsingException(error)).liftTo[IO]

    def count[A](values: List[A]): Map[A, Int] =
        values.foldLeft(Map.empty[A, Int]): (collected, value) =>
            collected.updatedWith(value):
                case Some(count) => Some(count + 1)
                case None        => Some(1)

    def itemCounts[A](): Pipe[IO, List[A], (A, Int)] =
        _.map(count).flatMap(counts => Stream.emits(counts.toSeq))

    def multiplyFirst3(values: List[Long]): IO[Long] =
        IO(values)
            .map(_.take(3))
            .flatTap: items =>
                IO.println(s"Selected $items")
            .flatMap:
                case first :: second :: third :: Nil =>
                    IO(first * second * third)
                case items =>
                    IO.raiseError(
                        Exception(s"Expected three results, got '$items'."))

    def solve: Pipe[IO, Path, Solution] = inputs =>
        inputs
            .through(Input.read)
            .evalMap: input =>
                val sortedIDs = Stream.eval(input.compileContents)
                    .evalMap(parse)
                    .through(itemCounts[ThingID]())
                    .compile
                    .toList
                    .map(_.sortBy(-_._2))
                    .map(_.map(_._1.toLong))

                val mostCommon = sortedIDs
                    .flatMap(multiplyFirst3)

                val leastCommon =
                    sortedIDs.map(_.reverse).flatMap(multiplyFirst3)

                (mostCommon, leastCommon)
                    .mapN: (mostCommon, leastCommon) =>
                        Solution(
                            input.hash,
                            Stream.emits(
                                Seq(
                                    "Most common: " + mostCommon.toString(),
                                    "\n",
                                    "Least common: " + leastCommon.toString())))
