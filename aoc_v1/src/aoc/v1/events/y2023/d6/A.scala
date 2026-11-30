package aoc.v1.events.y2023.d6

import aoc.v1._

object A:

    val solve: Warp[Input, String] =
        Day6Input.asMultipleRaces
            .multiWarp(
                Warp.startAt[Race]
                    .move(_.waysToBeat)
            )
            .move(_.product)
            .move(_.toString)
