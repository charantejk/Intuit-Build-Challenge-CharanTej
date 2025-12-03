package com.build.challenge.assignment1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoundedBlockingQueueTest {

    @Test
    void constructorRejectsNonPositiveCapacity() {
        assertThrows(IllegalArgumentException.class,
                () -> new BoundedBlockingQueue<>(0));
        assertThrows(IllegalArgumentException.class,
                () -> new BoundedBlockingQueue<>(-5));
    }

    @Test
    void putRejectsNull() {
        BoundedBlockingQueue<String> queue = new BoundedBlockingQueue<>(1);
        assertThrows(NullPointerException.class, () -> queue.put(null));
    }

    @Test
    void simplePutAndTakeWorkInOrder() throws InterruptedException {
        BoundedBlockingQueue<Integer> queue = new BoundedBlockingQueue<>(3);
        queue.put(10);
        queue.put(20);

        assertEquals(2, queue.size());
        assertEquals(10, queue.take());
        assertEquals(1, queue.size());
        assertEquals(20, queue.take());
        assertTrue(queue.isEmpty());
    }

    @Test
    void queueBlocksWhenFullAndResumesAfterTake() throws Exception {
        BoundedBlockingQueue<Integer> queue = new BoundedBlockingQueue<>(1);
        queue.put(1); // now full

        Thread producer = new Thread(() -> {
            try {
                queue.put(2); // should block until an item is taken
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();

        Thread.sleep(100); // give producer time to block

        assertTrue(queue.isFull());
        assertEquals(1, queue.size());

        // This should unblock the producer
        assertEquals(1, queue.take());

        producer.join(500);

        assertEquals(1, queue.size()); // now holds "2"
    }
}
