fun main() {

    val RED = "roygbv"
    val ORANGE  = "oygbvr"
    val YELLOW = "ygbvro"
    val GREEN  = "gbvroy"
    val BLUE = "bvroyg"
    val VIOLET = "vroygb"

    fun getPos(color: Char): String {
        return when(color) {
            'o' -> ORANGE
            'y' -> YELLOW
            'g' -> GREEN
            'b' -> BLUE
            'v' -> VIOLET
            else -> RED
        }
    }

    fun part1(input: String): Int {
        var currentPos = 'r'
        var count = 0
        for (color in input) {
            val posString = getPos(currentPos)
            val colorPos = posString.lastIndexOf(color)
            count += if (colorPos == 0) {
                6
            } else {
                colorPos
            }
            currentPos = color
        }
        return count
    }

    fun part2(input: String): Int {
        var output = input
        for (color in ORANGE) {
            output = output.toList().sortedBy { it != color }.joinToString("")
        }
        return part1(output)
    }


    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("/input/Day02_test")
    part1(testInput[0]).println()
    check(part1(testInput[0]) == 16)

    part2(testInput[0]).println()
    check(part2(testInput[0]) == 32)

    // Read the input from the `src/Day02.txt` file.
    val input = readInput("/input/Day02")
    part1(input[0]).println()
    part2(input[0]).println()
}
