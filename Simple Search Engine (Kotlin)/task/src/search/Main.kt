package search

import java.io.File
import java.io.FileNotFoundException

fun findAll(peopleList: MutableList<String>, invertedIndex: MutableMap<String, MutableSet<Int>>) {
    println()
    println("Enter a name or email to search all matching people.")

    val terms = readln().trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.map { it.lowercase() }
    val matches = if (terms.isEmpty()) {
        emptyList()
    } else {
        peopleList.indices.filter { index ->
            terms.all { term ->
                index in invertedIndex[term].orEmpty()
            }
        }
    }

    if (matches.isEmpty()) {
        println("No matching people found.")
    } else {
        println()
        val outputStr = if (matches.size == 1) {
            "${matches.size} person found:"
        } else {
            "${matches.size} persons found:"
        }
        println(outputStr)
        matches.forEach {
            println(peopleList[it])
        }
    }
}

fun findAny(peopleList: MutableList<String>, invertedIndex: MutableMap<String, MutableSet<Int>>) {
    println()
    println("Enter a name or email to search all matching people.")

    val terms = readln().trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.map { it.lowercase() }
    val matches = if (terms.isEmpty()) {
        emptyList()
    } else {
        peopleList.indices.filter { index ->
            terms.any { term ->
                index in invertedIndex[term].orEmpty()
            }
        }
    }

    if (matches.isEmpty()) {
        println("No matching people found.")
    } else {
        println()
        val outputStr = if (matches.size == 1) {
            "${matches.size} person found:"
        } else {
            "${matches.size} persons found:"
        }
        println(outputStr)
        matches.forEach {
            println(peopleList[it])
        }
    }
}

fun findNone(peopleList: MutableList<String>, invertedIndex: MutableMap<String, MutableSet<Int>>) {
    println()
    println("Enter a name or email to search all matching people.")

    val terms = readln().trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.map { it.lowercase() }
    val matches = if (terms.isEmpty()) {
        emptyList()
    } else {
        peopleList.indices.filter { index ->
            terms.none { term ->
                index in invertedIndex[term].orEmpty()
            }
        }
    }

    if (matches.isEmpty()) {
        println("No matching people found.")
    } else {
        println()
        val outputStr = if (matches.size == 1) {
            "${matches.size} person found:"
        } else {
            "${matches.size} persons found:"
        }
        println(outputStr)
        matches.forEach {
            println(peopleList[it])
        }
    }
}

fun findPerson(peopleList: MutableList<String>, invertedIndex: MutableMap<String, MutableSet<Int>>) {
    println()
    println("Select a matching strategy: ALL, ANY, NONE")
    val matchStrategy = readln()

    when (matchStrategy) {
        "ALL" -> findAll(peopleList, invertedIndex)
        "ANY" -> findAny(peopleList, invertedIndex)
        "NONE" -> findNone(peopleList, invertedIndex)
        else -> {
            println()
            println("Incorrect option! Try again.")
        }
    }
}

fun printPeople(peopleList: MutableList<String>) {
    println()
    println("=== List of people ===")
    for (person in peopleList) {
        println(person)
    }
}

fun main(args: Array<String>) {
    val peopleList = mutableListOf<String>()
    val invertedIndex = mutableMapOf<String, MutableSet<Int>>()
    if (args.size == 2) {
        if (args[0] == "--data") {
            try {
                val inputFile = File(args[1])
                var lineCounter = 0

                inputFile.useLines { lines ->
                    lines.forEach { line ->
                        peopleList.add(line)
                        val terms = line.split(" ").map { it.lowercase() }

                        for (term in terms) {
                            if (invertedIndex.isEmpty()) {
                                invertedIndex[term] = mutableSetOf(lineCounter)
                            } else {
                                if (invertedIndex.containsKey(term)) {
                                    invertedIndex[term]?.add(lineCounter)
                                } else {
                                    invertedIndex[term] = mutableSetOf(lineCounter)
                                }
                            }
                        }
                        lineCounter++
                    }
                }
            } catch (_: FileNotFoundException) {
                println("The input file is not found!")
                return
            }
        }
    } else {
        println("No input file provided!")
        return
    }

    var menuChoice: Int

    while (true) {
        println()
        println("=== Menu ===")
        println("1. Find a person")
        println("2. Print all people")
        println("0. Exit")
        menuChoice = readln().toInt()

        when (menuChoice) {
            1 -> findPerson(peopleList, invertedIndex)
            2 -> printPeople(peopleList)
            0 -> break
            else -> {
                println()
                println("Incorrect option! Try again.")
            }
        }
    }

    println()
    println("Bye!")
}
