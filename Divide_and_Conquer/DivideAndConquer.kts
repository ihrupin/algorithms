// One polling station and the number of votes it counted.
data class Station(val name: String, val votes: Int)

// A friend taking part in the "who is the tallest?" tournament.
data class Person(val name: String, val cm: Int)

fun countVotes(stations: List<Station>): Int {
    // conquer: one station? just count it (base case)
    if (stations.size == 1) {
        return stations[0].votes
    }
    // 1. divide: split in half
    val mid = stations.size / 2
    // 2. conquer: solve each half the same way
    val left = countVotes(stations.subList(0, mid))
    val right = countVotes(stations.subList(mid, stations.size))
    // 3. combine: add the two answers
    return left + right
}

fun tallest(people: List<Person>): Person {
    // conquer: one person? they're the tallest (base case)
    if (people.size == 1) {
        return people[0]
    }
    // 1. divide: split in half
    val mid = people.size / 2
    // 2. conquer: find the tallest in each half
    val a = tallest(people.subList(0, mid))
    val b = tallest(people.subList(mid, people.size))
    // 3. combine: keep the taller one
    return if (a.cm > b.cm) a else b
}

// Same as countVotes, plus printing. "depth" is only used for indentation.
fun countVotesTraced(stations: List<Station>, depth: Int = 0): Int {
    val pad = "    ".repeat(depth)
    if (stations.size == 1) {
        println("${pad}station ${stations[0].name}: ${stations[0].votes}")
        return stations[0].votes
    }
    println("${pad}split ${stations.size} stations into ${stations.size / 2} + ${stations.size - stations.size / 2}")
    val mid = stations.size / 2
    val left = countVotesTraced(stations.subList(0, mid), depth + 1)
    val right = countVotesTraced(stations.subList(mid, stations.size), depth + 1)
    println("$pad$left + $right = ${left + right}")
    return left + right
}

fun main() {
    // Example 1: counting the votes of a whole country
    val stations = listOf(
        Station("A", 12), Station("B", 7), Station("C", 9), Station("D", 15),
        Station("E", 6), Station("F", 11), Station("G", 8), Station("H", 10)
    )
    println("Total votes: ${countVotes(stations)}")       // 78

    // Example 2: who is the tallest?
    val people = listOf(
        Person("Zoe", 170), Person("Lily", 155), Person("Leo", 185), Person("Theo", 160),
        Person("Finn", 190), Person("Nora", 165), Person("Sam", 180), Person("Marco", 175)
    )
    val winner = tallest(people)
    println("The tallest is ${winner.name} (${winner.cm} cm)")   // Finn (190 cm)

    // The same votes again, but this time we print every step,
    // so you can see the problem being split and the answers glued back together
    println()
    println("Step by step:")
    countVotesTraced(stations)
}

main()
