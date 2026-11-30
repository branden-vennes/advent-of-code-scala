package aoc.v2.years.y26.d01

import cats.effect.IO
import fs2.io.file.Files
import fs2.io.file.Path
import fs2.text

object Day01:
    def solve(filePath: Path): IO[Unit] =
        for
            contents <- Files[IO]
                .readAll(filePath)
                .through(text.utf8.decode)
                .compile
                .string
            _ <- IO.println("no solution yet")
        yield ()
