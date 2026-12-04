package aoc.v2.years.y26.d03

class Day03Tests extends munit.CatsEffectSuite:
    test("when corners given sample #1 with one square, counts one square"):
        /*
          #...#
          .....
          .....
          .....
          #...#
         */

        val trees = List(
            0 -> 0,
            0 -> 4,
            4 -> 0,
            4 -> 4)

        val expected = List(
            Square(
                0 -> 0,
                0 -> 4,
                4 -> 0,
                4 -> 4))

        Day03.squares(trees).map(assertEquals(_, expected))

    test("when squaresWithRotation given sample #1 with one square, counts one square"):
        /*
         *.#...
         *....#
         *.....
         *#....
         *...#.
         */

        val trees = List(
            0 -> 1,
            1 -> 4,
            3 -> 0,
            4 -> 3)

        val expected = List(
            Square(
                0 -> 1,
                1 -> 4,
                3 -> 0,
                4 -> 3))

        Day03.squaresWithRotation(trees).map(assertEquals(_, expected))
