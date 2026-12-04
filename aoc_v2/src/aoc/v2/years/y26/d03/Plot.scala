package aoc.v2.years.y26.d03

import cats.parse.Parser

enum Plot:
    case Tree, Dirt

object Plot:
    val parser: Parser[Plot] =
        Parser.char('.')
            .as(Dirt)
            .orElse(Parser.char('#').as(Tree))
