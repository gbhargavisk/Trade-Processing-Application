package org.example.messaging

import com.crankuptheamps.client.Client
//Your response subscriber successfully received the response JSON from AMPS.
object TradeResponseSubscriber {            //The response subscriber listens to trade-responses, while your original subscriber listens to trade-input.

  def main(args: Array[String]): Unit = {

    val client = new Client("TradeResponseSubscriber")

    try {
      client.connect("tcp://localhost:9007/amps/json")
      client.logon()

      println("Response Subscriber connected!")
      println("Waiting for responses on trade-responses topic")

      val stream = client.subscribe("trade-responses")

      try {
        stream.forEach(message => {
          println("Trade response received from AMPS:")
          println(message.getData)
        })
      } finally {
        stream.close()
      }

    } finally {
      client.close()
    }
  }
}//Run in this order
//1. Start your AMPS server in Ubuntu.
//2. Run TradeResponseSubscriber.scala.
//3. Run your existing TradeSubscriber.scala.
//4. Run App.scala.

//Important: Run the response subscriber before publishing the trade so it is already listening when the response arrives.