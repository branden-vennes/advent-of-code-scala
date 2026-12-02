package aoc.v2.years.y26.d02

import cats.data.NonEmptyList

class Day02Tests extends munit.CatsEffectSuite:
    test("pairs returns expected from list 1, 2, 3, 4"):
        val input = List(1, 2, 3, 4)
        val expected = List(1 -> 2, 2 -> 3, 3 -> 4)

        Day02.pairs(input).map(assertEquals(_, expected))

    test("countSteps returns expected from roygbv"):
        val input = Program(NonEmptyList.of(
            Waypoint.R,
            Waypoint.O,
            Waypoint.Y,
            Waypoint.G,
            Waypoint.B,
            Waypoint.V))

        val expected = 11

        Day02.countSteps(input).map(assertEquals(_, expected))

    test("countSteps returns expected from vbgyor"):
        val input = Program(NonEmptyList.of(
            Waypoint.V,
            Waypoint.B,
            Waypoint.G,
            Waypoint.Y,
            Waypoint.O,
            Waypoint.R))

        val expected = 30

        Day02.countSteps(input).map(assertEquals(_, expected))

    test("countSteps returns expected from vvvvvv"):
        val input = Program(NonEmptyList.of(
            Waypoint.V,
            Waypoint.V,
            Waypoint.V,
            Waypoint.V,
            Waypoint.V,
            Waypoint.V))

        val expected = 35

        Day02.countSteps(input).map(assertEquals(_, expected))
