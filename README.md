# Algorithms in Kotlin

This repo is a collection of algorithm examples. Each Kotlin example is a single, self-contained
[Kotlin script](https://kotlinlang.org/docs/command-line.html#run-scripts) (`*.kts`) that you can
run directly, with no project or build step required.

```
Sorting/InsertionSort/insertion_sort.kts
Sorting/QuickSort/quick_sort.kts
Sorting/MergeSort/merge_sort.kts
Sorting/BubbleSort/bubble_sort.kts
Searching/Binary_search/binary_search.kts
Graph/Dijkstra/dijkstra.kts
Graph/Is_graph_has_cirles/is_graph_has_circles.kts
Linked_List/Reverse_a_linked_list/reverse_a_linked_list.kts
Linked_List/Reverse_a_linked_list_in_groups_of_a_given_size/reverse_a_linked_list_in_groups_of_a_given_size.kts
Recursion/recursion.kts
Divide_and_Conquer/divide_and_conquer.kts
Dynamic_Programming/Longest_Common_Subsequence/kotlin/longest_common_subsequence.kts
```

Some topics also have examples in other languages (e.g. `Dynamic_Programming/Longest_Common_Subsequence/python`)
— run those with the usual tools for that language.

## Running a Kotlin script

You need the Kotlin command-line compiler. On macOS with Homebrew:

```bash
brew install kotlin
```

(It pulls in a JDK automatically if you don't already have one. See the
[official docs](https://kotlinlang.org/docs/command-line.html) for other platforms.)

Then run any example by pointing `kotlinc` at its `.kts` file:

```bash
kotlinc -script Sorting/InsertionSort/insertion_sort.kts
```

A shorter `kotlin <file>.kts` also works on most installs, but on recent Kotlin versions it prints
a deprecation warning before running — `kotlinc -script` is the safe, warning-free way to run a
single script.

Every script is independent: it only touches its own file, so you can run, copy, or edit any one
of them without affecting the others.
