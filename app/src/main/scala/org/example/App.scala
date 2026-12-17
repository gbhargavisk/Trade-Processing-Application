//Now we want AMPS to receive the incoming trade first and let the subscriber process it.

package org.example

import org.example.model.Trade
import org.example.json.TradeJson
import org.example.messaging.TradePublisher

object App {
  def main(args: Array[String]): Unit = {

    // Create multiple trades
    val trades = List(
      Trade("TRD10001", "GOOGL", 50, 175.25, "BUY", "NEW"),
      Trade("TRD10002", "AAPL", 30, 190.50, "SELL", "NEW"),
      Trade("TRD10003", "MSFT", 20, 420.75, "BUY", "NEW"),
      Trade("TRD10004", "MSFT", 50, 480.75, "SELL", "NEW")
    )

    // Publish each trade to AMPS
    trades.foreach { trade =>

      val tradeJson = TradeJson.toJson(trade)

      println("Publishing Trade:")
      println(tradeJson)

      TradePublisher.publishMessage("trade-input", tradeJson)
    }
  }
}


//Previously, App.scala directly called TradeService.processTrade(). Now we want AMPS to receive the incoming trade first and let the subscriber process it.
/*
package org.example

import org.example.model.Trade
import org.example.json.TradeJson
import org.example.messaging.TradePublisher

object App {

  def main(args: Array[String]): Unit = {

    val trade = Trade(
      "TRD10001",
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
}*/
/*
Your TRD10001 record is now visible in SQL Server.

This confirms your complete flow works on your personal laptop:
1. App publishes trade JSON to AMPS (trade-input).
2. TradeSubscriber receives the message.
3. Jackson deserializes JSON into a Scala Trade object.
4. Trade validation succeeds.
5. JDBC inserts the trade into SQL Server (TradeDB).
6. Subscriber publishes the SUCCESS response to AMPS (trade-responses).
 */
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