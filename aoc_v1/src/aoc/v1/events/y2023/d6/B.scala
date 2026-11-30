package aoc.v1.events.y2023.d6

import aoc.v1._

object B:
    val solve: Warp[Input, String] =
        Day6Input.superRace
            .move(_.waysToBeat)
            .move(_.toString)
