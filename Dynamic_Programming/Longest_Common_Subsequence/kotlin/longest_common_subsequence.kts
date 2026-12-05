fun main() {
    val first = "ABCBDAB"
    val second = "BDCABA"

    val table = buildLengthTable(first, second)
    println("LCS length of \"$first\" and \"$second\": ${table[first.length][second.length]}")
    println("One such subsequence: \"${reconstruct(first, second, table)}\"")
}

// table[i][j] = length of the LCS of first.substring(0, i) and second.substring(0, j)
fun buildLengthTable(first: String, second: String): Array<IntArray> {
    val table = Array(first.length + 1) { IntArray(second.length + 1) }
    for (i in 1..first.length) {
        for (j in 1..second.length) {
            table[i][j] = if (first[i - 1] == second[j - 1]) {
                table[i - 1][j - 1] + 1
            } else {
                maxOf(table[i - 1][j], table[i][j - 1])
            }
        }
    }
    return table
}

// Walk the table back from the bottom-right corner to read off one LCS.
fun reconstruct(first: String, second: String, table: Array<IntArray>): String {
    val result = StringBuilder()
    var i = first.length
    var j = second.length
    while (i > 0 && j > 0) {
        when {
            first[i - 1] == second[j - 1] -> {
                result.append(first[i - 1])
                i--
                j--
            }
            table[i - 1][j] >= table[i][j - 1] -> i--
            else -> j--
        }
    }
    return result.reverse().toString()
}

main()
