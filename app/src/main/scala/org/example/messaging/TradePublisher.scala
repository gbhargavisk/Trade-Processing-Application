package org.example.messaging

import com.crankuptheamps.client.Client

object TradePublisher {

  def publishMessage(topic: String, message: String): Unit = {

    val client = new Client("TradeProcessingPublisher")

    try {
      client.connect("tcp://localhost:9007/amps/json")
      client.logon()
      client.publish(topic, message)

      println("Message published successfully!")

    } finally {
      client.close()
    }
  }
}

//Method	Purpose
//connect()	Connects to AMPS server
//logon()	Logs in to AMPS
//publish()	Publishes a message to a topic