package aoc.v2.years.y26.d01

class ThingIDTests extends munit.FunSuite:
    test("toLong returns expected"):
        val thing = ThingID('1', '2', '3')
        val expected = 123L
        assertEquals(thing.toLong, expected)
