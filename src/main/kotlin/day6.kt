import common.Input

fun main() {
    val input = Input.day(6)
    println(day6A(input))
    println(day6B(input))
}

fun day6A(input: Input): String {
    val nodes = Node.instructionsToNodes(input)
    val xLines = getXLines(nodes)
    val midLine = xLines[xLines.size / 2]
    return midLine[midLine.size / 2].id
}

fun day6B(input: Input): String {
    val nodes = Node.instructionsToNodes(input)
    val xLines = getXLines(nodes)
    val node1Pos = getPos("1", xLines)
    val node2Pos = getPos("2", xLines)
    val node3Pos = getPos("3", xLines)
    val node2026Pos = getPos("2026", xLines)

    /*
    Manually analyzing.

    The light with ID 1 goes at coordinates 47,30.
    The light with ID 2 goes at coordinates 29,59.
    The light with ID 3 goes at coordinates 56,35.

    The light with ID 1 is positioned at 13,36.
    The light with ID 2 is positioned at 31,7.
    The light with ID 3 is positioned at 4,31.

    Looks rotated 180 degrees.
     */

    val x2026 = -node2026Pos.first + (47 + node1Pos.first)
    val y2026 = -node2026Pos.second + (30 + node1Pos.second)

    return "$x2026,$y2026"
}

private class Node(
    val id: String,
) {
    val neighbours = mutableSetOf<Node>()

    companion object {
        fun instructionsToNodes(input: Input): List<Node> {
            val nodes = Regex("""\d+""").findAll(input.text).map { it.value }.toSet().map { Node(it) }
            input.lines.forEach { line ->
                val digits = Regex("""\d+""").findAll(line).map { it.value }.toList()
                val node = nodes.first { it.id == digits[0] }
                val rest = nodes.filter { digits.drop(1).contains(it.id) }
                node.neighbours.addAll(rest)
                rest.forEach { it.neighbours.add(node) }
            }
            return nodes
        }
    }
}

private fun findLines(nodes: List<Node>): List<List<Node>> {
    val corners = nodes.filter { it.neighbours.size == 2 }
    val lines = mutableListOf<List<Node>>()
    val queue = mutableListOf(listOf(corners[0]))
    val explored = mutableListOf(corners[0])
    while (true) {
        val v = queue.removeFirst()
        if(v.size > 1 && corners.contains(v.last())) {
            lines.add(v)
            if(lines.size == 2) {
                return lines
            }
        } else {
            v.last().neighbours.forEach {
                if(!explored.contains(it)) {
                    queue.add(v + it)
                    explored.add(it)
                }
            }
        }
    }
}

private fun getPos(id: String, xLines: List<List<Node>>): Pair<Int, Int> {
    val y = xLines.indexOfFirst { line -> line.any { it.id == id } }
    val x = xLines[y].indexOfFirst { it.id == id }
    return x to y
}

private fun getXLines(nodes: List<Node>): List<List<Node>> {
    val lines = findLines(nodes)
    val xLines = mutableListOf(lines[0])
    for(y in 1 ..< lines[1].size) {
        val nextLine = mutableListOf<Node>()
        for(node in xLines.last()) {
            val nextNode = node.neighbours.first { !xLines.flatten().contains(it) }
            nextLine.add(nextNode)
        }
        xLines.add(nextLine)
    }
    return xLines
}