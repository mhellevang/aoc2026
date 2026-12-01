fun main() {
    val input = readInput("Day01")
    println(part1(input))
    println(part2(input))
}

private fun sortedByCount(input: List<String>) =
    input.groupingBy { it }.eachCount().entries.sortedBy { it.value }.map { it.key.toInt() }

private fun part1(input: List<String>) = sortedByCount(input).takeLast(3).reduce { a, b -> a * b }

private fun part2(input: List<String>) = sortedByCount(input).take(3).reduce { a, b -> a * b }
