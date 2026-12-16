
package org.example.messaging

import com.crankuptheamps.client.Client
import org.example.json.TradeJson
import org.example.service.TradeService
import org.example.model.Trade

import scala.collection.mutable.ArrayBuffer
import java.util.concurrent.{Executors, TimeUnit}
import scala.util.control.NonFatal

object TradeSubscriber {

  def main(args: Array[String]): Unit = {

    val client = new Client("TradeProcessingSubscriber")

    try {
      client.connect("tcp://localhost:9007/amps/json")
      client.logon()

      println("Subscriber connected!")
      println("Waiting for trades on topic: trade-input")

      val stream = client.subscribe("trade-input")

      val batchSize = 1000
      val tradeBuffer = ArrayBuffer.empty[Trade]
      val lock = new Object

      TradePublisher.withPublisher { publish =>

        def flushBatch(): Unit = lock.synchronized {
          if (tradeBuffer.nonEmpty) {

            val trades = tradeBuffer.toList
            tradeBuffer.clear()

            val responses = TradeService.processTradesBatch(trades)

            responses.foreach { response =>
              val responseJson =
                TradeJson.responseToJson(response)

              publish("trade-responses", responseJson)
            }

            println(s"Batch processed: ${trades.size} trades")
          }
        }

        val scheduler =
          Executors.newSingleThreadScheduledExecutor()

        scheduler.scheduleAtFixedRate(
          new Runnable {
            override def run(): Unit = {
              try {
                flushBatch()
              } catch {
                case NonFatal(e) =>
                  println("Scheduled batch processing error: " + e.getMessage)
              }
            }
          },
          2,
          2,
          TimeUnit.SECONDS
        )

        try {
          stream.forEach { message =>

            val trade = TradeJson.fromJson(message.getData)

            val shouldFlush = lock.synchronized {
              tradeBuffer += trade
              tradeBuffer.size >= batchSize
            }

            if (shouldFlush) {
              flushBatch()
            }
          }

        } finally {
          scheduler.shutdownNow()
          flushBatch()
          stream.close()
        }
      }

    } finally {
      client.close()
    }
  }
}

/*
package org.example.messaging

import com.crankuptheamps.client.Client
import org.example.json.TradeJson
import org.example.service.TradeService
import org.example.model.Trade
import scala.collection.mutable.ArrayBuffer

object TradeSubscriber {
  def main(args: Array[String]): Unit = {
    val client = new Client("TradeProcessingSubscriber")

    try {
      client.connect("tcp://localhost:9007/amps/json")
      client.logon()

      println("Subscriber connected!")
      println("Waiting for trades on topic: trade-input")

      val stream = client.subscribe("trade-input")
      val batchSize = 1000
      val tradeBuffer = ArrayBuffer.empty[Trade]

      TradePublisher.withPublisher { publish =>

        def flushBatch(): Unit = {
          if (tradeBuffer.nonEmpty) {
            val trades = tradeBuffer.toList
            tradeBuffer.clear()

            val responses = TradeService.processTradesBatch(trades)

            responses.foreach { response =>
              val responseJson =
                TradeJson.responseToJson(response)

              publish("trade-responses", responseJson)
            }

            println(s"Batch processed: ${trades.size} trades")
          }
        }

        try {
          stream.forEach { message =>
            val trade = TradeJson.fromJson(message.getData)
            tradeBuffer += trade

            if (tradeBuffer.size >= batchSize) {
              flushBatch()
            }
          }
        } finally {
          flushBatch()
          stream.close()
        }
      }

    } finally {
      client.close()
    }
  }
}*/
/*
package org.example.messaging

import com.crankuptheamps.client.Client
import org.example.json.TradeJson
import org.example.service.TradeService
import org.example.model.Trade
import scala.collection.mutable.ArrayBuffer

object TradeSubscriber {

  def main(args: Array[String]): Unit = {

    val client = new Client("TradeProcessingSubscriber")

    try {
      client.connect("tcp://localhost:9007/amps/json")
      client.logon()

      println("Subscriber connected!")
      println("Waiting for trades on topic: trade-input")

      val stream = client.subscribe("trade-input")

      val batchSize = 1000
      val tradeBuffer = ArrayBuffer.empty[Trade]

      def flushBatch(): Unit = {

        if (tradeBuffer.nonEmpty) {

          val trades = tradeBuffer.toList
          tradeBuffer.clear()

          val responses = TradeService.processTradesBatch(trades)

          responses.foreach { response =>

            val responseJson = TradeJson.responseToJson(response)

            TradePublisher.publishMessage(
              "trade-responses",
              responseJson
            )
          }

          println(s"Batch processed: ${trades.size} trades")
        }
      }

      try {
        stream.forEach(message => {

          val trade = TradeJson.fromJson(message.getData)

          tradeBuffer += trade

          if (tradeBuffer.size >= batchSize) {
            flushBatch()
          }

        })

      } finally {
        try {
          flushBatch()
        } finally {
          stream.close()
        }
      }

    } finally {
      client.close()
    }
  }
}
 */
/*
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
*/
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
//Instead of just printing the incoming message, the subscriber should deserialize it, send it to TradeService, and publish the response.
/*
package org.example.messaging

import com.crankuptheamps.client.Client

object TradeSubscriber {
  def main(args: Array[String]): Unit = {

    val client = new Client("TradeProcessingSubscriber")

    try {
      client.connect("tcp://localhost:9007/amps/json")
      client.logon()

      println("Subscriber connected!")
      println("Waiting for messages on topic: trades")

      val stream = client.subscribe("trades")

      try {
        stream.forEach(message => {
          println("Message received from AMPS:")
          println(message.getData)
        })
      } finally {
        stream.close()
      }

    } finally {
      client.close()
    }
  }
}*/
//Output: //Keep your AMPS server running in Ubuntu.
//Subscriber connected!
//Waiting for messages on topic: trades

//After running main we get
//Message received from AMPS:
//{"tradeId":"TRD10006","status":"SUCCESS","message":"Trade inserted successfully"}