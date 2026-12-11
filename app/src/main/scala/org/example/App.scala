//Previously, App.scala directly called TradeService.processTrade(). Now we want AMPS to receive the incoming trade first and let the subscriber process it.

package org.example

import org.example.model.Trade
import org.example.json.TradeJson
import org.example.messaging.TradePublisher

object App {

  def main(args: Array[String]): Unit = {

    val trade = Trade(
      "TRD100024",
      "GOOGL",
      50,
      175.25,
      "BUY",
      "NEW"
    )

    // Convert Trade object into JSON
    val tradeJson = TradeJson.toJson(trade)

    println("Incoming Trade JSON:")
    println(tradeJson)

    // Publish incoming trade to AMPS
    TradePublisher.publishMessage("trade-input", tradeJson)
  }
}
/*
Output:  //We have completed the main end-to-end AMPS integration up to this point.
Subscriber connected!
Waiting for trades on topic: trade-input

Incoming trade received:
{"tradeId":"TRD10008","symbol":"GOOGL","quantity":50,"price":175.25,"side":"BUY","status":"NEW"}
Trade processing response:
TradeResponse(TRD10008,SUCCESS,Trade inserted successfully)

Message published successfully!
 */
/*package org.example

import org.example.model.Trade
import org.example.service.TradeService
import org.example.json.TradeJson
import org.example.messaging.TradePublisher

object App {  //Testing response JSON
//App.scala directly called TradeService.processTrade()

  def main(args: Array[String]): Unit = {

    val trade = Trade(
      "TRD10006",
      "MSFT",
      100,
      420.50,
      "BUY",
      "NEW"
    )

    val response = TradeService.processTrade(trade)

    println("Trade Processing Response:")
    println(response)

    val responseJson = TradeJson.responseToJson(response)

    TradePublisher.publishMessage("trades", responseJson) //AMPS publishing integration

    println("\nResponse JSON:")
    println(responseJson)
  }
}*/
/*Output:
Trade Processing Response:
TradeResponse(TRD10006,SUCCESS,Trade inserted successfully)
Message published successfully!

Response JSON:
{"tradeId":"TRD10005","status":"SUCCESS","message":"Trade inserted successfully"}
 */

//1. SQL Server: The trade TRD10005 was successfully inserted into the Trades table.
//2. AMPS Publisher: The publish() call completed successfully and printed the confirmation.
//3. Jackson: The TradeResponse was successfully converted into JSON.
/*
Output:
Trade Processing Response:
TradeResponse(TRD10004,SUCCESS,Trade inserted successfully)

Response JSON:
{"tradeId":"TRD10004","status":"SUCCESS","message":"Trade inserted successfully"}
 */
/*package org.example

import org.example.model.Trade
import org.example.service.TradeService

object App { //test TradeService

  def main(args: Array[String]): Unit = {

    val trade1 = Trade(
      "TRD10002", "GOOGL", 50, 150.25, "BUY", "NEW"
    )

    val trade2 = Trade(
      "TRD10003", "AAPL", -10, 185.50, "BUY", "NEW"
    )

    println("Valid Trade:")
    println(TradeService.processTrade(trade1))

    println("\nInvalid Trade:")
    println(TradeService.processTrade(trade2))
  }
}*/
/*
Output:
Valid Trade:
Trade inserted successfully!

Invalid Trade:
Quantity must be greater than zero  check db
 */
/*
package org.example

import org.example.model.Trade
import org.example.repository.TradeRepository

object App {  //testing TradeRepository

  def main(args: Array[String]): Unit = {

    val trade = Trade(
      "TRD10001",
      "AAPL",
      100,
      185.50,
      "BUY",
      "NEW"
    )

    val result = TradeRepository.insertTrade(trade)

    if (result == 1) {
      println("Trade inserted successfully!")
    } else {
      println("Trade insertion failed!")
    }
  }
} //Output: Trade inserted successfully!
*/

/*
package org.example

import org.example.config.DatabaseConfig

object App { //Test the database connection from Scala

  def main(args: Array[String]): Unit = {

    try {
      val connection = DatabaseConfig.getConnection()

      println("Database connected successfully!")

      connection.close()

    } catch {
      case e: Exception =>
        println("Database connection failed!")
        e.printStackTrace()
    }
  }
}  //Output: Database connected successfully!
*/

/*
package org.example

import org.example.model.Trade
import org.example.service.TradeValidator

object App {      //Test TradeValidator
  def main(args: Array[String]): Unit = {
    // Valid trade
    val trade1 = Trade(
      "TRD10001", "AAPL", 100, 185.50, "BUY", "NEW"
    )

    // Invalid trade
    val trade2 = Trade(
      "TRD10002", "AAPL", -10, 185.50, "BUY", "NEW"
    )

    println("Valid Trade Result:")
    println(TradeValidator.validate(trade1))

    println("Invalid Trade Result:")
    println(TradeValidator.validate(trade2))
  }
}*/
/*
Output:
Valid Trade Result:
Right(Trade(TRD10001,AAPL,100,185.5,BUY,NEW))
Invalid Trade Result:
Left(Quantity must be greater than zero)
 */


/*package org.example

import org.example.model.Trade
import org.example.json.TradeJson

object App {
  def main(args: Array[String]): Unit = {

    // Sample JSON message
    val json =
      """
        {
          "tradeId": "TRD10001",
          "symbol": "AAPL",
          "quantity": 100,
          "price": 185.50,
          "side": "BUY",
          "status": "NEW"
        }
      """

    // Deserialization: JSON -> Trade object
    val trade: Trade = TradeJson.fromJson(json)

    println("Deserialized Trade:")
    println(trade)

    // Serialization: Trade object -> JSON
    val convertedJson = TradeJson.toJson(trade)

    println("Serialized JSON:")
    println(convertedJson)
  }
}*/
/*
Output: //Testing JSON serialization and deserialization
Deserialized Trade:
Trade(TRD10001,AAPL,100,185.5,BUY,NEW)
Serialized JSON:
{"tradeId":"TRD10001","symbol":"AAPL","quantity":100,"price":185.5,"side":"BUY","status":"NEW"}
 */
/*
 * This source file was generated by the Gradle 'init' task
 */
/*
package org.example

object App {
  def main(args: Array[String]): Unit = {
    println(greeting())
  }

  def greeting(): String = "Hello, world!"
}
*/