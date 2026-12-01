package aoc.v2

import cats.effect.IO
import fs2.Pipe
import fs2.Stream
import fs2.hashing.HashAlgorithm
import fs2.hashing.Hashing
import fs2.io.file.Files
import fs2.io.file.Path
import fs2.text

final case class Input(hash: Stream[IO, String], contents: Stream[IO, String]):
    def compileContents: IO[String] = contents.compile.string

object Input:
    val read: Pipe[IO, Path, Input] = stream =>
        stream.map: path =>
            val contentBytes = Files[IO].readAll(path)

            val hash =
                contentBytes.through(Hashing[IO].hash(HashAlgorithm.SHA256))
                    .flatMap(h => Stream.chunk(h.bytes))
                    .through(text.hex.encode)

            val contents = contentBytes.through(text.utf8.decode)

            Input(hash, contents)
