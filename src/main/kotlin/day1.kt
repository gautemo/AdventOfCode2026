import common.Input

fun main() {
    val input = Input.day(1)
    println(day1A(input))
    println(day1B(input))
}

fun day1A(input: Input): Int {
    return threeContainerIdsMultiplied(input) { pair ->
        pair.sortedByDescending { it.second }
    }
}

fun day1B(input: Input): Int {
    return threeContainerIdsMultiplied(input) { pair ->
        pair.sortedBy { it.second }
    }
}

private fun threeContainerIdsMultiplied(
    input: Input,
    sort: (list: List<Pair<Int, Int>>) -> List<Pair<Int, Int>>
): Int {
    val sortedGrouped = sort(input.intLines.groupingBy { it }.eachCount().toList())
    return sortedGrouped[0].first * sortedGrouped[1].first * sortedGrouped[2].first
}