fun main() {

    fun String.shortestPeriod() = (1..length).first { period ->
        withIndex()
            .filter { (_, c,) -> c != '?' }
            .groupBy({ (i, _) -> i % period }, { (_, c) -> c })
            .all { (_, colors) -> colors.toSet().size == 1 }
    }

    fun part1(input: List<String>) = input.sumOf(String::shortestPeriod)

    fun part2(input: List<String>) = input.joinToString("").shortestPeriod()


    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("/input/Day04_test")
    part1(testInput).println()
    check(part1(testInput) == 16)

    part2(testInput).println()
    check(part2(testInput) == 29)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("/input/Day04")
    part1(input).println()
    part2(input).println()
}
