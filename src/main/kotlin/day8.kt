import common.Input
import kotlin.math.sqrt

fun main() {
    val input = Input.day(8)
    println(day8A(input))
    println(day8B(input))
}

fun day8A(input: Input): String {
    return findPassword(input.lines)
}

fun day8B(input: Input): String {
    return findPassword(input.lines, 100000000000000)
}

private fun findPassword(lines: List<String>, addPwStart: Long = 0): String {
    val seed = lines[0].split(": ")[1]
    val pwStart = lines[1].split(": ")[1].toLong() + addPwStart - 1
    val pwLength = lines[2].split(": ")[1].toInt()
    var pw = ""
    for(i in 0 ..< pwLength) {
        pw += findSeedPosition(seed, pwStart + i)
    }
    return pw
}

private fun findSeedPosition(seed: String, position: Long): Char {
    if(position < seed.length) {
        return seed[position.toInt()]
    }
    val trianglePosition = position - seed.length
    val step = getTriangleNumberReversed(trianglePosition)
    val stepOffset = trianglePosition - getTriangleNumber(step)
    return findSeedPosition(seed, 2 * step - stepOffset)
}

private fun getTriangleNumber(n: Long): Long {
    return (n * (n + 1)) / 2
}

private fun getTriangleNumberReversed(position: Long): Long {
    return ((-1 + sqrt(1 + 8 * position.toDouble()))/ 2).toLong()
}