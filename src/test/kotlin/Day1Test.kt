import common.Input
import de.infix.testBalloon.framework.core.testSuite
import kotlin.test.assertEquals

val Day1 by testSuite {
    val input = Input(
        """
        57
        57
        55
        57
        76
        78
        57
        45
        43
        78
        43
        76
        43
        78
        57
        45
        57
        76
        43
        43
        76
    """.trimIndent()
    )

    test("part 1 example") {
        assertEquals(186276, day1A(input))
    }

    test("part 2 example") {
        assertEquals(193050, day1B(input))
    }
}