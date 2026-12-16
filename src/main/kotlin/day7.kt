import common.Input

fun main() {
    val input = Input.day(7)
    //println(day7A(input))
    println(day7B(input)) // not 11578,15115
}

fun day7A(input: Input): String {
    return getLocationOf(input.lines, "SHOVEL")
}

fun day7B(input: Input): String {
    return getLocationOf(input.lines, "X")
}

private val isAtRegex = Regex("""\w+ is at (\d+),(\d+)""")
private val isFromRegex = Regex("""(\w+) is ([-+]\d+),([-+]\d+) from (\w+)""")
private val isBetweenRegex = Regex("""(\w+) is between (\w+) and (\w+)""")

private fun getLocationOf(lines: List<String>, goal: String): String {
    val locations = mutableMapOf<String, Pair<Int, Int>>()
    //val necessary = mutableSetOf(goal)
    val necessary = mutableSetOf(*lines.flatMap { line -> Regex("""[A-Z]+""").findAll(line).toList().map { it.value } }.toTypedArray())

    while (necessary.isNotEmpty()) {
        val foundLocatios = locations.size
        for (id in necessary.toList()) {
            calculateLocation(
                id,
                lines,
                { locations[it] },
                { necessary.add(it) },
                { solveId, pos ->
                    if(!locations.contains(solveId)) {
                        println("solved $solveId")
                    }
                    if(solveId == goal) {
                        return "${pos.first},${pos.second}"
                    }
                    locations[solveId] = pos
                    necessary.remove(solveId)
                }
            )
        }
        if(foundLocatios == locations.size) {
            val minY = locations.minOf { it.value.second }
            val minX = locations.minOf { it.value.first }
            val maxY = locations.maxOf { it.value.second }
            val maxX = locations.maxOf { it.value.first }
            for(y in minY .. maxY) {
                var line = ""
                for(x in minX .. maxX) {
                    line += if(locations.filter { it.value.first == x && it.value.second == y }.isNotEmpty()) "#" else "."
                }
                println(line)
            }
            throw Error("Unable to find anything")
        }
    }
    throw Error("Should have found $goal by now")
}

private inline fun calculateLocation(
    id: String,
    lines: List<String>,
    getPosition: (id: String) -> Pair<Int, Int>?,
    addNecessary: (id: String) -> Unit,
    setPosition: (id: String, pos: Pair<Int, Int>) -> Unit
) {
    val relatedLines = lines.filter { Regex("""\b$id\b""").containsMatchIn(it) }
    for (line in relatedLines) {
        isAtRegex.find(line)?.let {
            setPosition(id, it.groupValues[1].toInt() to it.groupValues[2].toInt())
        }
        isFromRegex.find(line)?.let { match ->
            val aId = match.groupValues[1]
            val bId = match.groupValues[4]
            if (aId == id) {
                getPosition(bId)?.let {
                    setPosition(id, it.first + match.groupValues[2].toInt() to it.second + match.groupValues[3].toInt())
                } ?: addNecessary(bId)
            } else {
                getPosition(aId)?.let {
                    setPosition(id, it.first - match.groupValues[2].toInt() to it.second - match.groupValues[3].toInt())
                } ?: addNecessary(aId)
            }
        }
        isBetweenRegex.find(line)?.let { match ->
            val aId = match.groupValues[1]
            val bId = match.groupValues[2]
            val cId = match.groupValues[3]

            val aPos = getPosition(aId)
            val bPos = getPosition(bId)
            val cPos = getPosition(cId)

            val pos = when (id) {
                aId if bPos != null && cPos != null -> {
                    (bPos.first + cPos.first) / 2 to (bPos.second + cPos.second) / 2
                }
                bId if aPos != null && cPos != null -> {
                    aPos.first + aPos.first - cPos.first to aPos.second + aPos.second - cPos.second
                }
                cId if aPos != null && bPos != null -> {
                    aPos.first + aPos.first - bPos.first to aPos.second + aPos.second - bPos.second
                }
                else -> null
            }
            if(pos != null) {
                setPosition(id, pos)
            }

            if (aPos == null) {
                addNecessary(aId)
            }
            if (bPos == null) {
                addNecessary(bId)
            }
            if (cPos == null) {
                addNecessary(cId)
            }

            for(other in relatedLines) {
                if(line != other) {
                    isBetweenRegex.find(other)?.let { otherMatch ->
                        if(setOf(bId, cId) ==
                            setOf(otherMatch.groupValues[2], otherMatch.groupValues[3])) {
                            getPosition(otherMatch.groupValues[1])?.let {
                                setPosition(aId, it)
                            } ?: addNecessary(otherMatch.groupValues[1])
                        }
                    }
                }
            }
        }
    }
}
