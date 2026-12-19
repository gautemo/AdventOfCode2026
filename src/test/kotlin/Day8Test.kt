import common.Input
import de.infix.testBalloon.framework.core.testSuite
import kotlin.test.assertEquals

val Day8 by testSuite {
    val input = Input("""
            Seed: abcde
            Password start: 60
            Password length: 8
        """.trimIndent())

    test("part 1") {
        assertEquals("dceacbed", day8A(input))
    }

    test("part 2") {
        assertEquals("edebcaac", day8B(input))
    }
}