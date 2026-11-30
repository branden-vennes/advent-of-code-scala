package aoc.v2

import cats.effect.IO
import fs2.Stream

final case class Solution(
    inputHash: Stream[IO, String],
    answer: Stream[IO, String]
):
    val compileHash: IO[String] = inputHash.compile.string

    val compileAnswer: IO[String] = answer.compile.string
