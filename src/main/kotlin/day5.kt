import common.Input
import kotlin.collections.set

fun main() {
    val input = Input.day(5)
    println(day5A(input))
    println(day5B(input))
}

fun day5A(input: Input): Int {
    val buttons = input.text.split(' ')
    val numbers = mutableMapOf(0 to 0)
    for (i in 0..2) {
        for (number in numbers.filter { it.value == i }.keys) {
            for (button in buttons) {
                numbers[buttonPress(button, number)] = i + 1
            }
        }
    }
    return numbers.keys.sum()
}

fun day5B(input: Input): Int {
    val buttons = input.text.split(' ')
    val numbers = mutableSetOf<Int>()
    val numbersQueue = mutableListOf(0)
    while (numbersQueue.isNotEmpty()) {
        val number = numbersQueue.removeFirst()
        for (button in buttons) {
            val newNumber = buttonPress(button, number)
            if(newNumber < 10_000 && !numbers.contains(newNumber)) {
                numbers.add(newNumber)
                numbersQueue.add(newNumber)
            }
        }
    }
    return numbers.sum()
}

private fun buttonPress(text: String, value: Int): Int {
    Regex("""\[(\d)]""").find(text)?.let {
        return (value.toString() + it.groupValues[1]).toInt()
    }
    Regex("""\[\*(\d)]""").find(text)?.let {
        return value * it.groupValues[1].toInt()
    }
    Regex("""\[/(\d)]""").find(text)?.let {
        return value / it.groupValues[1].toInt()
    }
    Regex("""\[(\d)->(\d)]""").find(text)?.let {
        return value.toString().replace(it.groupValues[1], it.groupValues[2]).toInt()
    }
    if (text == "[bksp]") {
        return value.toString().substring(0, value.toString().length - 1).toIntOrNull() ?: 0
    }
    if (text == "[oct]") {
        return value.toString(8).toInt()
    }
    throw Error("unable to identify button")
}