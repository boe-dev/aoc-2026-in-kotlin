fun main() {
    fun part1(input: String): Int {
        val pattern = "roygbv"
        var currentPosChar = 'r'
        return input.sumOf { nextChar ->
            val currentPos = pattern.lastIndexOf(currentPosChar)
            val nextPos = pattern.lastIndexOf(nextChar)
            currentPosChar = nextChar
            nextPos - currentPos + if (nextPos <= currentPos) 6 else 0
        }
    }

    fun part2(input: String): Int {
        val reorderedString = input.toList().sortedBy { "rvbgyo".indexOf(it) }.joinToString("")
        return part1(reorderedString)
    }

    fun part2calculation(input: String) = input.length * 6 - 5

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("/input/Day02_test")
    part1(testInput.first()).println()
    check(part1(testInput.first()) == 16)

    part2(testInput.first()).println()
    check(part2(testInput.first()) == 32)

    // Read the input from the `src/Day02.txt` file.
    val input = readInput("/input/Day02")
    part1(input.first()).println()
    part2(input.first()).println()
}
