package com.build.challenge.assignment1;

import java.util.Arrays;
import java.util.List;

/**
 * Demo application for Assignment 1: producer-consumer with blocking queue.
 */
public class ProducerConsumerApp {

    public static void main(String[] args) throws InterruptedException {
        List<Integer> data = Arrays.asList(1, 2, 3, 4, 5);

        SourceContainer<Integer> source = new SourceContainer<>(data);
        DestinationContainer<Integer> destination = new DestinationContainer<>();

        // Small capacity to visibly exercise blocking behavior
        BoundedBlockingQueue<Integer> queue = new BoundedBlockingQueue<>(2);

        Thread producerThread = new Thread(
                new Producer<>(source, queue),
                "Producer-Thread"
        );

        Thread consumerThread = new Thread(
                new Consumer<>(queue, destination, source.size()),
                "Consumer-Thread"
        );

        producerThread.start();
        consumerThread.start();

        producerThread.join();
        consumerThread.join();

        System.out.println("=== Final Result ===");
        System.out.println("Source items:      " + source.getItems());
        System.out.println("Destination items: " + destination.getStoredItems());
    }
}
