package aoc.v2.years.y26.d02

import cats.parse.Parser

enum Waypoint:
    case R, O, Y, G, B, V

object Waypoint:
    val parser: Parser[Waypoint] =
        Parser.char('r').as(R)
            .orElse(Parser.char('o').as(O))
            .orElse(Parser.char('y').as(Y))
            .orElse(Parser.char('g').as(G))
            .orElse(Parser.char('b').as(B))
            .orElse(Parser.char('v').as(V))

    def toIndex(value: Waypoint): Int =
        value match
        case R => 0
        case O => 1
        case Y => 2
        case G => 3
        case B => 4
        case V => 5

    def stepsBetween(start: Waypoint, end: Waypoint): Int =
        val startIndex = toIndex(start)
        val endIndex = toIndex(end)

        if startIndex >= endIndex
        then endIndex + 6 - startIndex
        else endIndex - startIndex

/*
 *
 * R O Y G B V R O Y G B  V
 * 0 1 2 3 4 5 6 7 8 9 10 11
 *
 */
