package aoc.v2.years.y26.d01

import cats.implicits.*

class Day01Tests extends munit.CatsEffectSuite:
    test("input parser parses non-empty input"):
        val input = "100\n200\n300\n\n"
        val expected = List(
            ThingID('1', '0', '0'),
            ThingID('2', '0', '0'),
            ThingID('3', '0', '0'))

        assertEquals(Day01.inputParser.parseAll(input), expected.asRight)

    test("count correctly counts non-empty list of items"):
        val items = List(
            ThingID('1', '0', '0'),
            ThingID('2', '0', '0'),
            ThingID('1', '0', '0'))

        val expected =
            Map(ThingID('1', '0', '0') -> 2, ThingID('2', '0', '0') -> 1)

        assertEquals(Day01.count(items), expected)
