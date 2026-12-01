fun main() {
    fun part1(input: List<String>): Int {
        return input
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key.toInt()}
            .reduce(Int::times)
    }

    fun part2(input: List<String>): Int {
        return input
            .groupingBy { it.toInt() }
            .eachCount()
            .entries
            .sortedBy { it.value }
            // another way for taking the first 3 of the list
            .let { (a,b,c) -> a.key * b.key * c.key }
    }


    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("/input/Day01_test")
    part1(testInput).println()
    check(part1(testInput) == 186276)

    part2(testInput).println()
    check(part2(testInput) == 193050)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("/input/Day01")
    part1(input).println()
    part2(input).println()
}
