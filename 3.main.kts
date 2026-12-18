#!/usr/bin/env kotlin

fun containsValue(arr: IntArray, target: Int) {
    var found = false
    for (n in arr) {
        if (n == target) {
            found = true
            break
        }
    }
    if (found) println("Yes") else println("No")
}

fun main() {
    containsValue(intArrayOf(8, 0, 1, 5), 1)   // Yes
}