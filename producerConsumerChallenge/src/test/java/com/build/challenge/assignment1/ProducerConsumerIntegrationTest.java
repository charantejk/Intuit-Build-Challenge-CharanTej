package com.build.challenge.assignment1;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProducerConsumerIntegrationTest {

    @Test
    void transfersAllItemsFromSourceToDestinationInOrder() throws InterruptedException {
        List<String> data = List.of("A", "B", "C", "D");
        SourceContainer<String> source = new SourceContainer<>(data);
        DestinationContainer<String> destination = new DestinationContainer<>();
        BoundedBlockingQueue<String> queue = new BoundedBlockingQueue<>(2);

        Thread producerThread = new Thread(new Producer<>(source, queue), "producer");
        Thread consumerThread = new Thread(
                new Consumer<>(queue, destination, source.size()),
                "consumer"
        );

        producerThread.start();
        consumerThread.start();

        producerThread.join();
        consumerThread.join();

        List<String> stored = destination.getStoredItems();
        assertEquals(data.size(), stored.size());
        assertEquals(data, stored);
    }

    @Test
    void handlesEmptySourceGracefully() throws InterruptedException {
        SourceContainer<Integer> source = new SourceContainer<>(Collections.emptyList());
        DestinationContainer<Integer> destination = new DestinationContainer<>();
        BoundedBlockingQueue<Integer> queue = new BoundedBlockingQueue<>(2);

        Thread producerThread = new Thread(new Producer<>(source, queue), "producer");
        Thread consumerThread = new Thread(
                new Consumer<>(queue, destination, source.size()),
                "consumer"
        );

        producerThread.start();
        consumerThread.start();

        producerThread.join();
        consumerThread.join();

        assertTrue(source.isEmpty());
        assertTrue(destination.isEmpty());
        assertTrue(queue.isEmpty());
    }

    @Test
    void consumerWithZeroItemsToConsumeDoesNothing() throws InterruptedException {
        SourceContainer<Integer> source = new SourceContainer<>(List.of(1, 2));
        DestinationContainer<Integer> destination = new DestinationContainer<>();
        BoundedBlockingQueue<Integer> queue = new BoundedBlockingQueue<>(2);

        Thread producerThread = new Thread(new Producer<>(source, queue), "producer");
        Thread consumerThread = new Thread(
                new Consumer<>(queue, destination, 0),
                "consumer"
        );

        producerThread.start();
        consumerThread.start();

        producerThread.join();
        consumerThread.join();

        assertEquals(0, destination.size());
        assertEquals(2, queue.size());
    }
}
