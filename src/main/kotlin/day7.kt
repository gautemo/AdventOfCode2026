import com.microsoft.z3.Context
import com.microsoft.z3.RatNum
import com.microsoft.z3.RealExpr
import com.microsoft.z3.Status
import common.Input

fun main() {
    val input = Input.day(7)
    println(day7A(input))
    println(day7B(input))
}

fun day7A(input: Input): String {
    return getLocationOf(input.lines, "SHOVEL")
}

fun day7B(input: Input): String {
    return getLocationOf(input.lines, "X")
}

private val isAtRegex = Regex("""(\w+) is at (\d+),(\d+)""")
private val isFromRegex = Regex("""(\w+) is ([-+]\d+),([-+]\d+) from (\w+)""")
private val isBetweenRegex = Regex("""(\w+) is between (\w+) and (\w+)""")

private fun getLocationOf(lines: List<String>, goal: String): String {
    return "${getLocation(lines, goal, false)},${getLocation(lines, goal, true)}"
}

private fun getLocation(lines: List<String>, goal: String, getY: Boolean): Int {
    val offset = if (getY) 1 else 0
    Context().use { ctx ->
        var goalConst: RealExpr? = null
        val solver = ctx.mkSolver()

        for (line in lines) {
            isAtRegex.find(line)?.let {
                solver.add(ctx.mkEq(ctx.mkRealConst(it.groupValues[1]), ctx.mkReal(it.groupValues[2 + offset])))
            }
            isFromRegex.find(line)?.let { match ->
                val aId = match.groupValues[1]
                val bId = match.groupValues[4]
                solver.add(
                    ctx.mkEq(
                        ctx.mkSub(ctx.mkRealConst(aId), ctx.mkRealConst(bId)),
                        ctx.mkReal(
                            match.groupValues[2 + offset]
                        )
                    )
                )
            }
            isBetweenRegex.find(line)?.let { match ->
                val aId = match.groupValues[1]
                val bId = match.groupValues[2]
                val cId = match.groupValues[3]

                val aConst = ctx.mkRealConst(aId)
                if (aId == goal) {
                    goalConst = aConst
                }

                solver.add(
                    ctx.mkEq(
                        ctx.mkSub(ctx.mkMul(ctx.mkReal(2), aConst), ctx.mkRealConst(bId), ctx.mkRealConst(cId)),
                        ctx.mkReal(0)
                    )
                )
            }
        }

        if (solver.check() == Status.SATISFIABLE) {
            val evaluation = solver.model.evaluate(goalConst, false)
            return (evaluation as RatNum).bigIntNumerator.toInt()
        }
        throw Error("not solvable")
    }
}
