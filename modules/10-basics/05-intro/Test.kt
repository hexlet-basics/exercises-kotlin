fun testSolution() {
    assert(captureOutput { main() } == "250 ₽\n")
}

object Test {
    @JvmStatic
    fun main(args: Array<String>) {
        testSolution()
    }
}
