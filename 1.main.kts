

fun getMin(arr: IntArray): Int {
    var min = arr[0]
    for (n in arr) {
        if (n < min) min = n
    }
    return min
}

fun main() {
    println(getMin(intArrayOf(8, 0, 1, 5)))   // 0
}