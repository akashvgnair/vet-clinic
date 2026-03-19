package com.akashvgnair.vetClinic.oops

class Queue<T> {
    private val queue: MutableList<T> = mutableListOf()

    fun enqueue(item: T) {
        queue.add(item)
    }

    fun dequeue(): T? {
        return try {
            queue.removeFirst()
        } catch (_: NoSuchElementException) {
            null
        }
    }

    fun peek(): T? {
        return try {
            queue[0]
        } catch (_: Exception) {
            null
        }
    }

    fun size(): Int = queue.size
}