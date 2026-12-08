import common.Input
import de.infix.testBalloon.framework.core.testSuite
import kotlin.test.assertEquals

val Day5 by testSuite {
    test("part 1") {
        assertEquals(4268, day5A(Input("[9] [*9] [/2] [1->9] [oct] [bksp]")))
    }

    test("part 2") {
        assertEquals(35332647, day5B(Input("[9] [*9] [/2] [1->9] [oct] [bksp]")))
    }
}