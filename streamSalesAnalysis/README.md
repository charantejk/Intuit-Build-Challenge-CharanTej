# Streams-Based Sales Data Analysis (Assignment 2)

This project implements Assignment 2 of the build challenge: analyzing sales
data from a CSV file using **Java Streams** and **functional programming
paradigms**.

## Features

- Parses `sales.csv` into strongly-typed `SaleRecord` objects
- Uses Java Streams to perform:
  - Total revenue calculation
  - Revenue by region
  - Revenue by product
  - Revenue by category
  - Monthly revenue (YearMonth)
  - Average order value
  - Top N products by revenue
- Unit tests for **all analysis methods**
- All analysis results are printed to the console

## Requirements

- Java 17+
- Maven 3.x

## Project Structure

See `src/main/java/com/build/challenge/assignment2` for:
- `SaleRecord` – domain model
- `CsvSalesLoader` – CSV loader
- `SalesAnalysis` – analysis methods using Streams
- `SalesAnalysisApp` – main program that prints results

Sample CSV is located at:

- `src/main/resources/sales.csv`

## Build

```bash
mvn clean compile
```

### Run

```bash
mvn exec:java
```

### Sample Output
![Output](image.png)

### Run tests

```bash
mvn test
```

![Test Cases Results](image-1.png)


