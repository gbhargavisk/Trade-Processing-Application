package org.example.messaging

import com.crankuptheamps.client.Client
import org.example.json.TradeJson
import org.example.service.TradeService

object TradeSubscriber {

  def main(args: Array[String]): Unit = {

    val client = new Client("TradeProcessingSubscriber")

    try {
      client.connect("tcp://localhost:9007/amps/json")
      client.logon()

      println("Subscriber connected!")
      println("Waiting for trades on topic: trade-input")

      val stream = client.subscribe("trade-input")

      try {
        stream.forEach(message => {

          println("Incoming trade received:")
          println(message.getData)

          // Convert JSON into Trade object
          val trade = TradeJson.fromJson(message.getData)

          // Process the trade
          val response = TradeService.processTrade(trade)

          println("Trade processing response:")
          println(response)

          // Convert response into JSON
          val responseJson = TradeJson.responseToJson(response)

          // Publish response to another topic
          TradePublisher.publishMessage("trade-responses", responseJson)

        })
      } finally {
        stream.close()
      }

    } finally {
      client.close()
    }
  }
}
/*
Output:  //Your duplicate trade handling is working correctly.
Subscriber connected!
Waiting for trades on topic: trade-input

Incoming trade received:
{"tradeId":"TRD10008","symbol":"GOOGL","quantity":50,"price":175.25,"side":"BUY","status":"NEW"}
Trade processing response:
TradeResponse(TRD10008,DUPLICATE,Trade ID already exists)
Message published successfully!
 */