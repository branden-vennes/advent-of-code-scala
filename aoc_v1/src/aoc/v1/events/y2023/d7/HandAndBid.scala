package aoc.v1.events.y2023.d7

import aoc.v1._

case class HandAndBid(hand: Hand, bid: Long)

object HandAndBid:
    val parse: Parse[HandAndBid] =
        Hand.parse
            .ignoring(Parse.whitespace)
            .followedBy(Parse.unsignedNum)
            .withParsed: (hand, bid) =>
                HandAndBid(hand, bid)
