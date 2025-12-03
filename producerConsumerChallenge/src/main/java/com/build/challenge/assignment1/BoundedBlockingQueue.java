package com.build.challenge.assignment1;

import java.util.LinkedList;
import java.util.Queue;

/**
 * A thread-safe bounded blocking queue implemented with wait/notify.
 *
 * @param <T> The type of elements held in this queue.
 */
public class BoundedBlockingQueue<T> {

    private final Queue<T> queue;
    private final int capacity;

    /**
     * Creates a new bounded blocking queue.
     *
     * @param capacity maximum number of elements the queue can hold; must be > 0
     * @throws IllegalArgumentException if capacity <= 0
     */
    public BoundedBlockingQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be > 0");
        }
        this.capacity = capacity;
        this.queue = new LinkedList<>();
    }

    /**
     * Inserts the specified element into this queue, waiting if necessary
     * for space to become available.
     *
     * @param item element to be added; must not be null
     * @throws InterruptedException if interrupted while waiting
     * @throws NullPointerException if item is null
     */
    public synchronized void put(T item) throws InterruptedException {
        if (item == null) {
            throw new NullPointerException("Null values are not allowed in the queue");
        }

        while (queue.size() == capacity) {
            wait();
        }

        queue.add(item);
        notifyAll(); // wake up waiting consumers
    }

    /**
     * Retrieves and removes the head of this queue, waiting if necessary
     * until an element becomes available.
     *
     * @return the head of this queue
     * @throws InterruptedException if interrupted while waiting
     */
    public synchronized T take() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }

        T item = queue.remove();
        notifyAll(); // wake up waiting producers
        return item;
    }

    /**
     * Returns the number of elements in this queue.
     */
    public synchronized int size() {
        return queue.size();
    }

    /**
     * Returns the maximum capacity of this queue.
     */
    public int capacity() {
        return capacity;
    }

    /**
     * Returns true if the queue is currently full.
     */
    public synchronized boolean isFull() {
        return queue.size() == capacity;
    }

    /**
     * Returns true if the queue is currently empty.
     */
    public synchronized boolean isEmpty() {
        return queue.isEmpty();
    }
}
