package aoc.v2.years.y26.d01

import cats.implicits._
import cats.parse.Parser
import cats.parse.Rfc5234.digit

final case class ThingID(first: Char, second: Char, third: Char):
    def toLong = show"$first$second$third".toLong

object ThingID:
    def apply(tuple: ((Char, Char), Char)): ThingID =
        ThingID(tuple._1._1, tuple._1._2, tuple._2)

    val parse: Parser[ThingID] = (digit ~ digit ~ digit).map(apply)
