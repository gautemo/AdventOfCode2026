import common.Input
import de.infix.testBalloon.framework.core.testSuite
import kotlin.test.assertEquals

val Day3 by testSuite {

    testSuite("part 1") {
        test("should be 1 square") {
            assertEquals(1, day3A(Input("""
            .#..#
            .....
            .....
            .#..#
            .....
        """.trimIndent())))
        }

        test("should be 2 squares") {
            assertEquals(2, day3A(Input("""
            #...#
            .....
            ..#.#
            .....
            #.#.#
        """.trimIndent())))
        }

        test("should be 5 squares") {
            assertEquals(5, day3A(Input("""
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """.trimIndent())))
        }

        test("should be 30 squares") {
            assertEquals(30, day3A(Input("""
            #####
            #####
            #####
            #####
            #####
        """.trimIndent())))
        }
    }

    testSuite("part 2") {
        test("should be 1 square") {
            assertEquals(1, day3B(Input("""
                .#...
                ....#
                .....
                #....
                ...#.
            """.trimIndent())))
        }

        test("should be 5 squares") {
            assertEquals(5, day3B(Input("""
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
            """.trimIndent())))
        }

        test("should be 196 squares") {
            assertEquals(196, day3B(Input("""
                #######
                #######
                #######
                #######
                #######
                #######
                #######
            """.trimIndent())))
        }
    }
}