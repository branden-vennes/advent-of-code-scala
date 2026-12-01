package aoc.v2

import cats.parse.Parser

final case class ParsingException(error: Parser.Error) extends Throwable:
    override def toString(): String =
        error.toString()
