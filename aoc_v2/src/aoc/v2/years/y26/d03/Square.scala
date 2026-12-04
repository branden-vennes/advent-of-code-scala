package aoc.v2.years.y26.d03

final case class Square(
    topLeft: (row: Int, col: Int),
    topRight: (row: Int, col: Int),
    bottomLeft: (row: Int, col: Int),
    bottomRight: (row: Int, col: Int)
)
