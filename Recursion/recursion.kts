// Recursion example #1: gift boxes.
// The gift is inside the smallest of several nested boxes. Opening a box
// is the same job every time ("look inside"), just on a smaller box,
// until there is no box left to open.
class Box(val gift: String? = null, val inside: Box? = null)

fun openBox(box: Box): String? {
    // stop rule (base case): no smaller box inside, so this is the gift
    if (box.inside == null) {
        return box.gift
    }
    // same job, smaller box
    return openBox(box.inside)
}

// Recursion example #2: which row am I in?
// In a dark cinema you can't count the rows, but you can ask the person
// sitting in front of you. They ask the person in front of them, and so
// on, until someone has nobody in front: that person is in row 1. Each
// answer then travels back up the chain, adding 1 along the way.
class Person(val name: String, val inFront: Person? = null)

fun myRow(person: Person): Int {
    // stop rule (base case): nobody in front, so this is row 1
    if (person.inFront == null) {
        return 1
    }
    // same question, one row closer to the front
    return myRow(person.inFront) + 1
}

fun forever(n: Int): Int {
    // no base case here on purpose - it never stops on its own
    return forever(n + 1)
}

fun main() {
    // Example 1: gift boxes
    val smallest = Box(gift = "A watch")
    val boxes = Box(inside = Box(inside = Box(inside = Box(inside = smallest))))
    println("Opening 5 nested boxes...")
    println("Found: ${openBox(boxes)}")

    // Example 2: which row am I in?
    val lily = Person("Lily")                    // row 1, nobody in front
    val theo = Person("Theo", inFront = lily)
    val nora = Person("Nora", inFront = theo)
    val zoe = Person("Zoe", inFront = nora)
    val maya = Person("Maya", inFront = zoe)      // the one asking
    println("${maya.name} is in row ${myRow(maya)}")

    // Example 3: what happens without a stop rule
    // every call that is still waiting sits on the call stack; with no
    // base case the stack keeps growing until it runs out of room
    try {
        forever(1)
    } catch (e: StackOverflowError) {
        println("StackOverflowError: this is what happens when a recursive function has no base case.")
    }
}

main()
