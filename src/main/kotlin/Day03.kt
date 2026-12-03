import kotlin.time.measureTimedValue

fun main() {
    val input = readInput("Day03")
    println(measureTimedValue { part1(input) })
    println(measureTimedValue { part2(input) })
}

private fun part1(input: List<String>): Int {
    var counter = 0
    for (row in input.indices) {
        for (col in input[row].indices) {
            if (input[row][col] == '#') {
                counter += countSquaresFrom(row, col, input)
            }
        }
    }

    return counter
}

private fun countSquaresFrom(row: Int, col: Int, input: List<String>): Int {
    var counter = 0
    for (d in 1 until input.size - row) {
        if (isTree(row + d, col, input) && isTree(row, col + d, input) && isTree(row + d, col + d, input)) {
            counter++
        }
    }
    return counter
}

private fun isTree(row: Int, col: Int, input: List<String>): Boolean =
    input.getOrNull(row)?.getOrNull(col) == '#'

private fun part2(input: List<String>): Int = 0
