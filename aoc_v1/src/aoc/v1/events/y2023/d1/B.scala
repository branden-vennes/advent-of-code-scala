package aoc.v1.events.y2023.d1

import aoc.v1._

object B:
    val solve: Solution =
        Warp.startAt[Input]
            .calculate(_.readLines)
            .multiWarp(Day1.CalibrationValue.parseWithNumberWords)
            .move(_.map(_.number).sum.toString)
