package aoc.v2

import cats.parse.Parser
import cats.parse.Parser0
import cats.parse.Rfc5234.crlf
import cats.parse.Rfc5234.lf

object Parsers:
    def newlineSeparated[A](value: Parser[A]): Parser0[List[A]] =
        (value <* (lf.orElse(crlf))).rep0
