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
