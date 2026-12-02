package aoc.v2.years.y26.d02

import cats.parse.Parser
import cats.implicits.*

class WaypointTests extends munit.FunSuite:
    test("parser parses R"):
        val program = "r"
        val expected = Waypoint.R.asRight[Parser.Error]

        assertEquals(Waypoint.parser.parseAll(program), expected)

    test("parser parses O"):
        val program = "o"
        val expected = Waypoint.O.asRight[Parser.Error]

        assertEquals(Waypoint.parser.parseAll(program), expected)

    test("parser parses Y"):
        val program = "y"
        val expected = Waypoint.Y.asRight[Parser.Error]

        assertEquals(Waypoint.parser.parseAll(program), expected)

    test("parser parses G"):
        val program = "g"
        val expected = Waypoint.G.asRight[Parser.Error]

        assertEquals(Waypoint.parser.parseAll(program), expected)

    test("parser parses B"):
        val program = "b"
        val expected = Waypoint.B.asRight[Parser.Error]

        assertEquals(Waypoint.parser.parseAll(program), expected)

    test("parser parses V"):
        val program = "v"
        val expected = Waypoint.V.asRight[Parser.Error]

        assertEquals(Waypoint.parser.parseAll(program), expected)

    test("stepsBetween returns 6 when R and R"):
        val start = Waypoint.R
        val end = Waypoint.R
        val expected = 6

        assertEquals(Waypoint.stepsBetween(start, end), expected)

    test("stepsBetween returns 5 when O and R"):
        val start = Waypoint.O
        val end = Waypoint.R
        val expected = 5

        assertEquals(Waypoint.stepsBetween(start, end), expected)

    test("stepsBetween returns 1 when B and V"):
        val start = Waypoint.B
        val end = Waypoint.V
        val expected = 1

        assertEquals(Waypoint.stepsBetween(start, end), expected)

    test("stepsBetween returns 4 when Y and R"):
        val start = Waypoint.Y
        val end = Waypoint.R
        val expected = 4

        assertEquals(Waypoint.stepsBetween(start, end), expected)
