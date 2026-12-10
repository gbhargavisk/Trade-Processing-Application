//Currently, it handles Trade serialization and deserialization. We'll add response serialization.
package org.example.json

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.scala.{DefaultScalaModule, ScalaObjectMapper}
import org.example.model.{Trade, TradeResponse}

object TradeJson {
  private val mapper = new ObjectMapper() with ScalaObjectMapper

  mapper.registerModule(DefaultScalaModule)

  // Convert JSON into a Trade object
  def fromJson(json: String): Trade = {
    mapper.readValue[Trade](json)
  }

  // Convert a Trade object into JSON
  def toJson(trade: Trade): String = {
    mapper.writeValueAsString(trade)
  }

  def responseToJson(response: TradeResponse): String = {
    mapper.writeValueAsString(response)
  }
}
//1. fromJson() – JSON to Trade object.
//2. toJson() – Trade object to JSON.
//3. responseToJson() – TradeResponse object to JSON.
//Why do we need this?
//Our application needs to publish processing results as JSON messages through AMPS later.