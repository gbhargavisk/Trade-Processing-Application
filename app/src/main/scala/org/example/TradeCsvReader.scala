package org.example

import org.example.model.Trade
import scala.io.Source
import java.io.File

object TradeCsvReader {

  def readTrades(filePath: String): List[Trade] = {

    val source = Source.fromFile(filePath)      //Opens the CSV file

    try {
      source.getLines()
        .drop(1) // Skip CSV header
        .map { line =>

          val columns = line.split(",")

          Trade(
            columns(0),
            columns(1),
            columns(2).toInt,
            columns(3).toDouble,
            columns(4),
            columns(5)
          )
        }
        .toList

    } finally {
      source.close()
    }
  }

  def main(args: Array[String]): Unit = {

    val trades = readTrades("trades.csv")

    println("Total trades read: " + trades.size)

    println("First trade: " + trades.head)
  }
}
/*
Expected output:
Total trades read: 100000

First trade: Trade(
  TRD00001,
  GOOGL,
  2,
  101.0,
  BUY,
  NEW
)
 */