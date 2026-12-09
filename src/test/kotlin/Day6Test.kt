import common.Input
import de.infix.testBalloon.framework.core.testSuite
import kotlin.test.assertEquals

val Day6 by testSuite {
    test("part 1") {
        assertEquals("6", day6A(Input("""
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
        """.trimIndent())))
    }
}