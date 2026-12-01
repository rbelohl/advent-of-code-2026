import java.io.File

fun main(args: Array<String>) {
    val filename = args[0]

    val lines = File(filename).readLines()

    val ids = lines.map { line -> line.toInt() }

    val counts = mutableMapOf<Int, Int>()
    ids.forEach { id ->
        if (counts.containsKey(id))
            counts[id] = counts[id]!! + 1
        else
            counts[id] = 1
    }

    val part1 = counts.entries.sortedByDescending { it.value }
        .map { e -> e.key }
        .take(3)
        .reduce(Int::times)
    val part2 = counts.entries.sortedBy { it.value }
        .map { e -> e.key }
        .take(3)
        .reduce(Int::times)

    println(part1)
    println(part2)
}