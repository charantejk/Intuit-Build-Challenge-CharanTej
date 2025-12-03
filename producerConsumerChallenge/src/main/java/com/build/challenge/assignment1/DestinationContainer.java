package com.build.challenge.assignment1;

import java.util.ArrayList;
import java.util.List;

/**
 * Thread-safe container representing the destination of consumed data.
 *
 * @param <T> The type of elements stored in the container.
 */
public class DestinationContainer<T> {

    private final List<T> items = new ArrayList<>();

    /**
     * Stores an item in the destination container.
     *
     * @param item the item to store
     */
    public synchronized void store(T item) {
        items.add(item);
    }

    /**
     * Returns a snapshot copy of the stored items.
     */
    public synchronized List<T> getStoredItems() {
        return List.copyOf(items);
    }

    /**
     * Returns the number of stored items.
     */
    public synchronized int size() {
        return items.size();
    }

    /**
     * Returns true if no items are stored.
     */
    public synchronized boolean isEmpty() {
        return items.isEmpty();
    }
}
