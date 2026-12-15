# Trade Processing Application

## Project Overview

The Trade Processing Application is a Scala-based application that processes financial trade messages using AMPS (Advanced Message Processing System) and stores valid trade information in Microsoft SQL Server.

The application receives trade messages from an AMPS input topic, converts JSON messages into Scala objects, validates the trades, stores valid trades in the database, and publishes processing results to an AMPS output topic.

## Technologies Used

- Scala 2.13.12 – Application development
- Gradle 8.14.3 – Build and dependency management
- AMPS 5.3.5 – Message publishing and subscribing
- Jackson – JSON serialization and deserialization
- Microsoft SQL Server – Trade data storage
- JDBC – Database connectivity
- IntelliJ IDEA – Development environment

## Application Workflow

1. Receive Trade: The application publishes trade messages to the AMPS input topic `trade-input`.
2. Subscribe: TradeSubscriber subscribes to the input topic and receives trade messages.
3. Deserialize JSON: Jackson converts incoming JSON messages into Scala Trade objects.
4. Validate Trade: TradeValidator checks whether the trade data is valid.
5. Store Trade: Valid trades are inserted into the SQL Server database using JDBC.
6. Publish Response: The application publishes the processing result to the AMPS output topic `trade-responses`.

## Project Structure

```text
TradeProcessingApplication/
│
├── app/
│   └── src/
│       ├── main/
│       │   └── scala/
│       │       └── org/example/
│       │           ├── App.scala
│       │           ├── model/
│       │           │   ├── Trade.scala
│       │           │   └── TradeResponse.scala
│       │           ├── json/
│       │           │   └── TradeJson.scala
│       │           ├── service/
│       │           │   └── TradeService.scala
│       │           ├── validation/
│       │           │   └── TradeValidator.scala
│       │           ├── repository/
│       │           │   └── TradeRepository.scala
│       │           ├── database/
│       │           │   └── DatabaseConfig.scala
│       │           └── messaging/
│       │               ├── TradePublisher.scala
│       │               └── TradeSubscriber.scala
│       │
│       └── test/
│
├── gradle/
├── gradlew
├── gradlew.bat
├── settings.gradle
└── README.md
```

## AMPS Topics

| Topic | Purpose |
|---|---|
| `trade-input` | Receives incoming trade messages |
| `trade-responses` | Publishes trade processing results |

## Example Trade Message

```json
{
  "tradeId": "TRD10008",
  "symbol": "GOOGL",
  "quantity": 50,
  "price": 175.25,
  "side": "BUY",
  "status": "NEW"
}
```

## Example Processing Results

**Successful Trade:**

```json
{
  "tradeId": "TRD10008",
  "status": "SUCCESS",
  "message": "Trade processed successfully"
}
```

**Invalid Trade:**

```json
{
  "tradeId": "TRD10008",
  "status": "FAILED",
  "message": "Quantity must be greater than zero"
}
```

## Prerequisites

Before running the application, ensure the following are installed and configured:

- Java JDK
- Scala 2.13.12
- Gradle 8.14.3
- AMPS Server
- Microsoft SQL Server
- IntelliJ IDEA

Configure the database connection details in `DatabaseConfig.scala` and ensure that the AMPS server is running on the configured connection.

## How to Run

**Step 1: Clone the repository**

```bash
git clone https://github.com/gbhargavisk/Trade-Processing-Application.git
```

**Step 2: Navigate to the project**

```bash
cd Trade-Processing-Application
```

**Step 3: Build the project**

Windows:

```powershell
.\gradlew.bat clean build
```

Linux:

```bash
./gradlew clean build
```

**Step 4: Start the AMPS Server**

Ensure the AMPS server is running and accessible.

**Step 5: Run the Trade Subscriber**

Run `TradeSubscriber.scala` to subscribe to the `trade-input` topic and process incoming trades.

**Step 6: Run the Application**

Run `App.scala` to publish trade messages to the AMPS input topic.

**Step 7: Verify the Results**

- Check the subscriber console for processing results.
- Verify successfully processed trades in SQL Server.
- Check the AMPS `trade-responses` topic for published responses.

## Key Features

- AMPS-based message publishing and subscribing.
- JSON serialization and deserialization using Jackson.
- Trade validation and processing.
- SQL Server database integration using JDBC.
- Success and failure response handling.
- Gradle-based project build and dependency management.

## Conclusion

This project demonstrates an end-to-end trade processing workflow using Scala, AMPS, Jackson, Gradle, and Microsoft SQL Server. It provides practical experience with message-driven applications, JSON handling, validation, and database integration.
