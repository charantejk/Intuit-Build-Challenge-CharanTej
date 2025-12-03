package com.build.challenge.assignment1;

import java.util.Collections;
import java.util.List;

/**
 * Immutable container representing the source of data for the producer.
 *
 * @param <T> The type of elements in the container.
 */
public class SourceContainer<T> {

    private final List<T> items;

    /**
     * Constructs a SourceContainer with a defensive copy.
     *
     * @param items list of items to be produced; if null, treated as empty list
     */
    public SourceContainer(List<T> items) {
        if (items == null) {
            this.items = List.of();
        } else {
            this.items = List.copyOf(items);
        }
    }

    /**
     * Returns an unmodifiable view of the items.
     */
    public List<T> getItems() {
        return Collections.unmodifiableList(items);
    }

    /**
     * Returns number of items in this container.
     */
    public int size() {
        return items.size();
    }

    /**
     * Returns true if this container has no items.
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }
}
