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

fun forever(n: Int): Int {
    // no base case here on purpose - it never stops on its own
    return forever(n + 1)
}
