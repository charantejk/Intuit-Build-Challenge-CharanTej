# Producer–Consumer Challenge (Assignment 1)

This project implements a classic **producer–consumer** pattern with a custom
**bounded blocking queue** using `wait`/`notify`, as required by the build challenge
instructions.

## Features

- Custom `BoundedBlockingQueue<T>` (no `java.util.concurrent.BlockingQueue`)
- Thread-safe producer and consumer using `wait()` / `notifyAll()`
- Clean separation of concerns:
  - `SourceContainer<T>` – immutable source of data
  - `DestinationContainer<T>` – thread-safe sink for consumed data
  - `Producer<T>` – pushes items into the queue
  - `Consumer<T>` – pulls items from the queue
- JUnit 5 unit tests:
  - Queue behavior and edge cases
  - Producer–consumer integration

## Requirements

- Java 17 (or compatible)
- Maven 3.x

## How to Build

```bash
mvn clean compile
```

## How to Run the Demo

```bash
mvn exec:java
```

## Sample Output
![Output](image.png)

This demonstrates that:

All items were produced and consumed.
Ordering is preserved from source to destination.
Results are printed to the console as required.

## How to Run Tests

```bash
mvn test
```
![Test Case Results](image-1.png)