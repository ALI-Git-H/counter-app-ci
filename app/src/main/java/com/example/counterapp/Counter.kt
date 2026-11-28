package com.example.counterapp

class Counter(initial: Int = 0) {

    var value: Int = initial
        private set

    fun increment() {
        value++
    }

    fun decrement() {
        if (value > 0) value--
    }

    fun reset() {
        value = 0
    }
}
