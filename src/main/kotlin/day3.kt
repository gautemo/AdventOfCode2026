import common.Input

fun main() {
    val input = Input.day(3)
    println(day3A(input))
    println(day3B(input))
}

fun day3A(input: Input): Int {
    var squares = 0
    for(y in input.lines.indices) {
        for(x in input.lines[y].indices) {
            if(input.lines[y][x] == '#') {
                squares += treeHasSquares(x, y, input.lines)
            }
        }
    }
    return squares
}

fun day3B(input: Input): Int {
    var squares = 0
    for(y in input.lines.indices) {
        for(x in input.lines[y].indices) {
            if(input.lines[y][x] == '#') {
                squares += treeHasSquaresAlsoRotated(x, y, input.lines)
            }
        }
    }
    return squares
}

private fun treeHasSquares(x: Int, y: Int, lines: List<String>): Int {
    var squares = 0
    for(distance in 1 ..< minOf(lines[y].length - x, lines.size - y)) {
        if(lines[y][x + distance] == '#' &&
            lines[y + distance][x] == '#' &&
            lines[y + distance][x + distance] == '#') {
            squares++
        }
    }
    return squares
}

private fun treeHasSquaresAlsoRotated(x: Int, y: Int, lines: List<String>): Int {
    var squares = 0
    for(distanceX in 1 ..< lines[y].length - x) {
        for(distanceY in 0 ..< lines.size - y) {
            if(lines[y + distanceY][x + distanceX] == '#' &&
                lines.getOrNull(y + distanceX)?.getOrNull(x - distanceY) == '#' &&
                lines.getOrNull(y + distanceX + distanceY)?.getOrNull(x + distanceX - distanceY) == '#') {
                squares++
            }
        }
    }
    return squares
}