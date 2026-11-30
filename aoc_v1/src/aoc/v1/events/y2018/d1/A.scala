package aoc.v1.events.y2018.d1
import aoc.v1._

object A:
    val solve: Solution =
        Warp.startAt[Input]
            .calculate(_.readLines)
            .multiWarp(Day1.parseChange)
            .move(_.sum)
            .move(_.toString)
