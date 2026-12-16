package org.example.messaging

import com.crankuptheamps.client.Client

object TradePublisher {

  def withPublisher(publishAction: ((String, String) => Unit) => Unit): Unit = {
    val client = new Client("TradeResponsePublisher")

    try {
      client.connect("tcp://localhost:9007/amps/json")
      client.logon()

      val publish: (String, String) => Unit =
        (topic, message) => client.publish(topic, message)

      publishAction(publish)

    } finally {
      client.close()
    }
  }

  def publishMessages(topic: String, messages: Iterator[String]): Unit = {

    val client = new Client("TradeProcessingPublisher")

    try {
      client.connect("tcp://localhost:9007/amps/json")
      client.logon()

      var count = 0

      messages.foreach { message =>
        client.publish(topic, message)
        count += 1
      }

      println("Total messages published: " + count)

    } finally {
      client.close()
    }
  }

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
/*
package org.example.messaging

import com.crankuptheamps.client.Client

object TradePublisher {

  def publishMessages(topic: String, messages: Iterator[String]): Unit = {

    val client = new Client("TradeProcessingPublisher")

    try {
      client.connect("tcp://localhost:9007/amps/json")
      client.logon()

      var count = 0

      messages.foreach { message =>
        client.publish(topic, message)
        count += 1
      }

      println("Total messages published: " + count)

    } finally {
      client.close()
    }
  }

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
*/
//Method	Purpose
//connect()	Connects to AMPS server
//logon()	Logs in to AMPS
//publish()	Publishes a message to a topic