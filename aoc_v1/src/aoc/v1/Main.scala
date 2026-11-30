package aoc.v1

import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent._
import scala.concurrent.duration.Duration
import scala.util._

@main
def main(args: String*): Unit =
    println("hello")
    val solve = Problem
        .parseArgs
        .warp(Solution.solve)
        .jump(args)

    solve.onComplete:
        case Success(result) =>
            println(s"result = $result")
        case Failure(e: Throwable) =>
            e.printStackTrace()

    Await.ready(solve, Duration.Inf)
