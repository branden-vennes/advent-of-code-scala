package aoc.v2.years.y26.d03

import aoc.v2.Input
import aoc.v2.ParsingException
import aoc.v2.Solution
import cats.data.NonEmptyList
import cats.effect.IO
import cats.implicits._
import cats.parse.Parser
import cats.parse.Rfc5234.lf
import fs2.Pipe
import fs2.Stream
import fs2.io.file.Path

object Day03:
    val parseForest: Parser[NonEmptyList[NonEmptyList[Plot]]] =
        (Plot.parser.rep <* lf).rep <* lf

    def squares(treeCoords: List[(row: Int, col: Int)]): IO[List[Square]] =
        val treeCoordsStream = Stream.evalSeq(IO(treeCoords))

        treeCoordsStream
            .flatMap: coord =>
                val rightCornerCandidates = treeCoordsStream.filter: other =>
                    other.col > coord.col && other.row === coord.row

                rightCornerCandidates.flatMap: right =>
                    val sideLength = right.col - coord.col

                    val bottomCornerCandidates = treeCoordsStream.filter:
                        candidate =>
                            candidate.row - sideLength === coord.row

                    val maybeBottomLeft = bottomCornerCandidates.filter:
                        candidate =>
                            candidate.col === coord.col

                    val maybeBottomRight = bottomCornerCandidates.filter:
                        candidate =>
                            candidate.col === right.col

                    maybeBottomLeft.flatMap: bottomLeft =>
                        maybeBottomRight.flatMap: bottomRight =>
                            Stream.emit(Square(
                                coord,
                                right,
                                bottomLeft,
                                bottomRight))
            .compile
            .toList

    def squaresWithRotation(treeCoords: List[(row: Int, col: Int)])
        : IO[List[Square]] =
        val treeCoordsStream = Stream.evalSeq(IO(treeCoords))

        treeCoordsStream
            .parEvalMapUnorderedUnbounded: coord =>
                val rightCornerCandidates = treeCoordsStream
                    .filter: other =>
                        other.row >= coord.row && other.col > coord.col

                rightCornerCandidates
                    .parEvalMapUnorderedUnbounded: rightCorner =>
                        val sideLengthX = rightCorner.col - coord.col
                        val sideLengthY = rightCorner.row - coord.row

                        val maybeBottomLeft = treeCoordsStream
                            .filter: candidate =>
                                candidate.row === coord.row + sideLengthX &&
                                    candidate.col === coord.col - sideLengthY

                        val maybeBottomRight = treeCoordsStream
                            .filter: candidate =>
                                candidate.row ===
                                    rightCorner.row + sideLengthX &&
                                    candidate.col ===
                                    rightCorner.col - sideLengthY

                        maybeBottomLeft
                            .flatMap: bottomLeft =>
                                maybeBottomRight.flatMap: bottomRight =>
                                    Stream.eval(IO(Square(
                                        coord,
                                        rightCorner,
                                        bottomLeft,
                                        bottomRight)))
                            .compile
                            .toList
                    .compile
                    .toList
                    .map(_.flatten)
            .compile
            .toList
            .map(_.flatten)

    def solve: Pipe[IO, Path, Solution] = inputs =>
        inputs
            .through(Input.read)
            .evalMap: input =>
                for
                    contents <- input.compileContents
                    forest <- parseForest.parseAll(
                        contents).leftMap(ParsingException(_)).liftTo[IO]
                    trees = forest
                        .toList
                        .zipWithIndex
                        .flatMap: (row, rowIndex) =>
                            row
                                .toList
                                .zipWithIndex.flatMap: (plot, columnIndex) =>
                                    plot match
                                    case Plot.Tree =>
                                        List(rowIndex -> columnIndex)
                                    case Plot.Dirt => List()
                    squares <- squares(trees)
                    squaresR <- squaresWithRotation(trees)
                    _ <- IO.println(
                        squaresR
                            .map(_.toString())
                            .mkString("\n"))
                    resultSquares = squares.length.show
                    resultWithRotation = squaresR.length.show
                yield Solution(
                    input.hash,
                    Stream.emits(Seq(resultSquares, "\n", resultWithRotation)))
