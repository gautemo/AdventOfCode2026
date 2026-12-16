import common.Input
import de.infix.testBalloon.framework.core.testSuite
import kotlin.test.assertEquals

val Day7 by testSuite {
    test("part 1") {
        assertEquals("10185,13797", day7A(Input("""
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
        """.trimIndent())))
    }

    test("part 2") {
        assertEquals("0,0", day7B(Input("""
            A is at 0,2
            SHOVEL is at 1,0
            D is +1,+0 from SHOVEL
            A is between B and C
            D is between B and E
            C is between D and E
            X is -10,+8 from E
        """.trimIndent())))
    }
}