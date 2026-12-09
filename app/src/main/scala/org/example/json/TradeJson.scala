package org.example.json

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.scala.{DefaultScalaModule, ScalaObjectMapper}
import org.example.model.Trade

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
}
