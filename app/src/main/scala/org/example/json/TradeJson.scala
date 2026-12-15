//Currently, it handles Trade serialization and deserialization and response serialization.
package org.example.json

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.scala.DefaultScalaModule
import org.example.model.{Trade, TradeResponse}

object TradeJson {

  private val mapper = new ObjectMapper()
  mapper.registerModule(DefaultScalaModule)

  def fromJson(json: String): Trade = mapper.readValue(json, classOf[Trade])

  def toJson(trade: Trade): String = mapper.writeValueAsString(trade)

  def responseToJson(response: TradeResponse): String = mapper.writeValueAsString(response)
}

//1. fromJson() – JSON to Trade object. deserialization
//2. toJson() – Trade object to JSON. serialization
//3. responseToJson() – TradeResponse object to JSON. Converts our processing result into JSON before publishing it to the trade-responses topic.