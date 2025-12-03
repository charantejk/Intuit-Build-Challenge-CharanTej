package com.build.challenge.assignment1;

/**
 * Producer that reads items from a SourceContainer and publishes them
 * into a shared BoundedBlockingQueue.
 *
 * @param <T> Type of items to produce.
 */
public class Producer<T> implements Runnable {

    private final SourceContainer<T> source;
    private final BoundedBlockingQueue<T> queue;

    public Producer(SourceContainer<T> source, BoundedBlockingQueue<T> queue) {
        if (source == null) {
            throw new IllegalArgumentException("source cannot be null");
        }
        if (queue == null) {
            throw new IllegalArgumentException("queue cannot be null");
        }
        this.source = source;
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            for (T item : source.getItems()) {
                queue.put(item);
                System.out.println(Thread.currentThread().getName()
                        + " - Produced: " + item);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
