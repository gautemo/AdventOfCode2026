import common.Input
import de.infix.testBalloon.framework.core.testSuite
import kotlin.test.assertEquals

val Day4 by testSuite {
    test("part 1") {
        assertEquals(16, day4A(Input("""
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
        """.trimIndent())))
    }

    test("part 2") {
        assertEquals(16, day4B(Input("""
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
        """.trimIndent())))
    }
}