package aoc.v1.events.y2019.d2

import aoc.v1._

object A:
    val solve: Solution =
        Day2.parseProgram
            .move: program =>
                0 ->
                    program
                        .updated(1, 12)
                        .updated(2, 2)
            .warp(Day2.runUntilHalt)
            .move(result => result(0))
            .move(_.toString)
