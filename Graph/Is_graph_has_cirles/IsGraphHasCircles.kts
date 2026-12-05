class Node(val name: String) {
    val neighbours: MutableList<Node> = mutableListOf()

    fun addNeighbour(neighbour: Node) {
        neighbours.add(neighbour)
    }

    override fun toString(): String {
        return "{$name, ${neighbours.map { it.name }}}"
    }
}

fun isGraphHasCircles(graph: List<Node>): Boolean {
    val countOfEdgesMultiple2 = graph.sumOf { it.neighbours.size }
    val countOfEdges = countOfEdgesMultiple2 / 2
    println("Count of edges = $countOfEdges")
    println("Count of nodes = ${graph.size}")
    return countOfEdges != graph.size - 1
}

fun main() {
    val nodeA = Node("A")
    val nodeB = Node("B")
    val nodeC = Node("C")
    val nodeD = Node("D")

    // set relations
    nodeA.addNeighbour(nodeB)
    nodeA.addNeighbour(nodeC)

    nodeB.addNeighbour(nodeA)
    nodeB.addNeighbour(nodeC)

    nodeC.addNeighbour(nodeA)
    nodeC.addNeighbour(nodeB)
    nodeC.addNeighbour(nodeD)

    nodeD.addNeighbour(nodeC)

    val graph = listOf(nodeA, nodeB, nodeC, nodeD)

    println("Graph=$graph")

    // The rule: we are looking for a graph without circles, i.e. a tree.
    // A tree is an undirected graph G that satisfies the following equivalent conditions:
    //  - G is connected and has no cycles.
    // OR
    //  - G is connected and has n - 1 edges, where n is the count of nodes.

    // 1. We need to check the graph for connectivity, but we assume it is connected, so we skip it.
    // 2. We need to check if the graph has n - 1 edges.

    println("Is Graph Has Circles = ${isGraphHasCircles(graph)}")
}

main()
