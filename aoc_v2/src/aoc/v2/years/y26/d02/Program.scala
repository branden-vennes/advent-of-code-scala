package aoc.v2.years.y26.d02

import cats.data.NonEmptyList
import cats.parse.Parser

final case class Program(waypoints: NonEmptyList[Waypoint])

object Program:
    val parser: Parser[Program] =
        Waypoint.parser.rep.map(apply)
