package com.build.challenge.assignment1;

/**
 * Consumer that takes items from a shared BoundedBlockingQueue
 * and stores them into a DestinationContainer.
 *
 * @param <T> Type of items to consume.
 */
public class Consumer<T> implements Runnable {

    private final BoundedBlockingQueue<T> queue;
    private final DestinationContainer<T> destination;
    private final int itemsToConsume;

    public Consumer(BoundedBlockingQueue<T> queue,
                    DestinationContainer<T> destination,
                    int itemsToConsume) {
        if (queue == null) {
            throw new IllegalArgumentException("queue cannot be null");
        }
        if (destination == null) {
            throw new IllegalArgumentException("destination cannot be null");
        }
        if (itemsToConsume < 0) {
            throw new IllegalArgumentException("itemsToConsume must be >= 0");
        }
        this.queue = queue;
        this.destination = destination;
        this.itemsToConsume = itemsToConsume;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < itemsToConsume; i++) {
                T item = queue.take();
                destination.store(item);
                System.out.println(Thread.currentThread().getName()
                        + " - Consumed: " + item);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
