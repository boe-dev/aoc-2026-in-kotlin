fun main() {
    fun part1(input: List<String>): Long {

        var count = 0L
        for (y in input.indices) {
            y.println()
            val trees = input[y].indices.filter { input[y][it] == '#' }
            trees.println()
            for (i in trees.indices) {
                for (j in i + 1 until trees.size) {
                    val x1 = input.size - trees[i]
                    val x2 = input.size - trees[j]
                    val y2 = y + (x2 - x1)

                    if (y2 < input.size &&
                        input[y2].getOrNull(x1) == '#' &&
                        input[y2].getOrNull(x2) == '#'
                    ) {
                        x1.println()
                        count++
                    }
                }
            }
        }
        return count
    }

    fun part2(input: List<String>): Int {
        return 0
    }


    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("/input/Day03_test")
    part1(testInput).println()
//    check(part1(testInput) == 186276)

//    part2(testInput).println()
//    check(part2(testInput) == 193050)

//     Read the input from the `src/Day01.txt` file.
    val input = readInput("/input/Day03")
//    part1(input).println()
//    part2(input).println()
}
