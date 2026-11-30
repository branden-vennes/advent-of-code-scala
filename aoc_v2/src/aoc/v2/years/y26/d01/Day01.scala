package aoc.v2.years.y26.d01

import aoc.v2.Input
import aoc.v2.Solution
import cats.effect.IO
import fs2.Pipe
import fs2.Stream
import fs2.io.file.Path

object Day01:
    def solve: Pipe[IO, Path, Solution] = inputs =>
        inputs
            .through(Input.read)
            .map(input =>
                Solution(input.hash, Stream.emit("not implemented yet!")))
