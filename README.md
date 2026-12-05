# Algorithms in Kotlin

This repo is a collection of algorithm examples. Each Kotlin example is a single, self-contained
[Kotlin script](https://kotlinlang.org/docs/command-line.html#run-scripts) (`*.kts`) that you can
run directly, with no project or build step required.

## Running a Kotlin script

You need the Kotlin command-line compiler. On macOS with Homebrew:

```bash
brew install kotlin
```

(It pulls in a JDK automatically if you don't already have one. See the
[official docs](https://kotlinlang.org/docs/command-line.html) for other platforms.)

Then run any example by pointing `kotlinc` at its `.kts` file:

```bash
kotlinc -script Sorting/InsertionSort/InsertionSort.kts
```

A shorter `kotlin <file>.kts` also works on most installs, but on recent Kotlin versions it prints
a deprecation warning before running — `kotlinc -script` is the safe, warning-free way to run a
single script.

Every script is independent: it only touches its own file, so you can run, copy, or edit any one
of them without affecting the others.
