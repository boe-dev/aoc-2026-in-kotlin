fun main() {
    fun part1(input: List<String>): Int {
        val buttons = input.first().split(" ").map { Instruction.parse(it) }

        val possibleNumbers =
            buttons.flatMap { i1 ->
                buttons.flatMap { i2 ->
                    buttons.map { i3 ->
                        i1.calc(i2.calc(i3.calc(0)))

                    }
                }
            }.distinct().sorted()

        return possibleNumbers.sum()
    }

    fun part2(input: List<String>): Int {
        val buttons = input.first().split(" ").map { Instruction.parse(it) }
        val distinctNumbers = mutableSetOf<Int>()
        val instructionNumSet = ArrayDeque(buttons.map { 0 to it})
        while (instructionNumSet.isNotEmpty()) {
            val (num, instruction) = instructionNumSet.removeFirst()
            val value = instruction.calc(num)
            if (value !in distinctNumbers && value < 10000) {
                distinctNumbers.add(value)
                instructionNumSet.addAll(buttons.map { value to it})
            }
        }
        return distinctNumbers.sum()
    }


    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("/input/Day05_test")
    part1(testInput).println()
    check(part1(testInput) == 4268)

    part2(testInput).println()
    check(part2(testInput) == 35332647)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("/input/Day05")
    part1(input).println()
    part2(input).println()
}

sealed class Instruction {
    class Divide(val x: Int) : Instruction() {
        override fun calc(v: Int): Int = v / this.x
        override fun toString(): String ="/${this.x}"
    }

    class Multiply(val x: Int) : Instruction() {
        override fun calc(v: Int): Int = v * this.x
        override fun toString(): String ="*${this.x}"
    }

    class Append(val x: Int) : Instruction() {
        override fun calc(v: Int): Int = v * 10 + this.x
        override fun toString(): String ="add ${this.x}"
    }

    data object Oct : Instruction() {
        override fun calc(v: Int): Int = v.toString(8).toInt()
        override fun toString(): String ="oct"
    }

    class Replace(val from: Int, val to: Int) : Instruction() {
        override fun calc(v: Int): Int = v.toString().replace(from.toString(), to.toString()).toInt()
        override fun toString(): String ="replace {$from with $to}"
    }

    abstract fun calc(v: Int): Int

    companion object {
        fun parse(definition: String): Instruction {
            val instructionText = definition.substring(1, definition.length - 1)
            return when {
                instructionText == "oct" -> Oct
                instructionText == "bksp" -> Divide(10)
                instructionText.startsWith("*") -> Multiply(instructionText.substring(1).toInt())
                instructionText.startsWith("/") -> Divide(instructionText.substring(1).toInt())
                instructionText.contains("->") -> Replace(
                    instructionText.substringBefore("->").toInt(),
                    instructionText.substringAfter("->").toInt()
                )

                else -> Append(instructionText.toInt())
            }
        }
    }
}
