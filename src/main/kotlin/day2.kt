import common.Input

private const val pattern = "roygbv"

fun main() {
    val input = Input.day(2)
    println(day2A(input))
    println(day2B(input))
}

fun day2A(input: Input): Int {
    var traveled = 0
    input.text.forEach {
        traveled += calculateDistance(traveled, it)
    }
    return traveled
}

fun day2B(input: Input): Int {
    var program = input.text
    var traveled = 0
    while (program.isNotEmpty()) {
        val best = program.maxBy { calculateDistance(traveled, it) }
        program = program.replaceFirst(best.toString(), "")
        traveled += calculateDistance(traveled, best)
    }
    return traveled
}

private fun calculateDistance(traveled: Int, to: Char): Int {
    val travelDistance = pattern.indexOf(to) - traveled % pattern.length
    return if(travelDistance > 0) travelDistance else pattern.length + travelDistance
}