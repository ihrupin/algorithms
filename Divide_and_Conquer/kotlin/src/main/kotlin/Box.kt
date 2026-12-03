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
