import common.Input

fun main() {
    val input = Input.day(4)
    println(day4A(input))
    println(day4B(input))
}

fun day4A(input: Input): Int {
    var instructions = 0
    input.lines.forEach { barcode ->
        instructions += fewestInstruction(barcode)
    }
    return instructions
}

fun day4B(input: Input): Int {
    return fewestInstruction(input.lines.joinToString(""))
}

private fun fewestInstruction(barcode: String): Int {
    for (i in 1 .. barcode.length) {
        if(matches(barcode, i)) {
            return i
        }
    }
    throw Error("Unable to find instruction for $barcode")
}

private fun matches(barcode: String, instructions: Int): Boolean {
    for(i in 0 until instructions) {
        val set = barcode
            .filterIndexed { index, ch -> index % instructions == i && ch != '?' }
            .toSet()
        if(set.size > 1) {
            return false
        }
    }
    return true
}