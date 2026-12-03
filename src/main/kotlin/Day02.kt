fun main() {
    val input = readInput("Day02").first()
    println(part1(input))
    println(part2(input))
}

val waypoints = "roygbv"

private fun calculateDistance(program: String): Int {
    var pos = 0
    var distanceTravelled = 0
    program.forEach {
        val index = waypoints.indexOf(it)
        var distance = index - pos
        if (distance <= 0) distance += 6
        distanceTravelled += distance
        pos = index
    }
    return distanceTravelled
}

private fun part1(input: String) = calculateDistance(input)

private fun part2(input: String): Int {
    val sorted = input.toList().sortedByDescending {
        when (val index = waypoints.indexOf(it)) {
            0 -> 6
            else -> index
        }
    }
    return calculateDistance(sorted.joinToString(""))
}