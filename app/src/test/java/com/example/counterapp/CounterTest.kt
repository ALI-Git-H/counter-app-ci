package com.example.counterapp

import org.junit.Assert.assertEquals
import org.junit.Test

class CounterTest {

    @Test
    fun startsAtZero() {
        assertEquals(0, Counter().value)
    }

    @Test
    fun increment_addsOne() {
        val counter = Counter()
        counter.increment()
        counter.increment()
        assertEquals(2, counter.value)
    }

    @Test
    fun decrement_doesNotGoBelowZero() {
        val counter = Counter()
        counter.decrement()
        assertEquals(0, counter.value)
    }

    @Test
    fun reset_setsValueToZero() {
        val counter = Counter(5)
        counter.reset()
        assertEquals(0, counter.value)
    }
}
