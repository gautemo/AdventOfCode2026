import common.Input
import de.infix.testBalloon.framework.core.testSuite
import kotlin.test.assertEquals

val Day2 by testSuite {
    testSuite("part 1") {
        val testCases = mapOf(
            "obbvb" to 16,
            "roygbv" to 11,
            "vbgyor" to 30,
            "vvvvvv" to 35,
        )

        for ((program, expectedDistance) in testCases) {
            test("$program travels $expectedDistance") {
                assertEquals(expectedDistance, day2A(Input(program)))
            }
        }
    }

    testSuite("part 2") {
        val testCases = mapOf(
            "rybryb" to 32,
            "vrvbvg" to 33,
            "groovyyoyo" to 55,
            "roygbvroygbvroygbv" to 103,
        )

        for ((program, expectedDistance) in testCases) {
            test("$program travels $expectedDistance") {
                assertEquals(expectedDistance, day2B(Input(program)))
            }
        }
    }
}