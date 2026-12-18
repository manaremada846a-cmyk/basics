#!/usr/bin/env kotlin

fun analyzeScores(scores: IntArray) {
    var sum = 0
    for (s in scores) sum += s
    val average = sum.toDouble() / scores.size

    var above = 0
    var below = 0
    var equal = 0
    for (s in scores) {
        if (s > average) above++
        else if (s < average) below++
        else equal++
    }
    println("Above average: $above")
    println("Below average: $below")
    println("Equal average: $equal")
}

fun main() {
    analyzeScores(intArrayOf(8, 5, 1, 3))
}