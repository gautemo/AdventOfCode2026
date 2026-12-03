package common

import java.io.File

class Input(val text: String) {
    val lines: List<String>
        get() = text.lines()
    val intLines: List<Int>
        get() = lines.map { it.toInt() }
    val chunks: List<String>
        get() = text.split("\n\n")

    companion object {
        fun day(nr: Int): Input {
            return Input(
                File(
                    Thread.currentThread()
                        .contextClassLoader
                        .getResource("day$nr.txt")!!
                        .toURI()
                ).readText().trimEnd()
            )
        }
    }
}