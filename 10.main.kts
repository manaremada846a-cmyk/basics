#!/usr/bin/env kotlin

fun selectionSort(arr: IntArray) {
    for (i in 0 until arr.size - 1) {
        var minIndex = i
        for (j in i + 1 until arr.size) {
            if (arr[j] < arr[minIndex]) minIndex = j
        }
        val temp = arr[i]
        arr[i] = arr[minIndex]
        arr[minIndex] = temp
    }
}

fun main() {
    val arr = intArrayOf(1, 0, 3, 6, 2, 5)
    selectionSort(arr)
    println(arr.contentToString())   // [0, 1, 2, 3, 5, 6]
}