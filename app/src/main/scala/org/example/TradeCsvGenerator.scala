package org.example

import java.io.PrintWriter
import java.io.File

object TradeCsvGenerator {

  def main(args: Array[String]): Unit = {

    val file = new File("trades.csv")
    val writer = new PrintWriter(file)  //Writes data into a file

    try {
      // CSV header
      writer.println(
        "tradeId,symbol,quantity,price,side,status"
      )

      val symbols = Array("GOOGL", "AAPL", "MSFT", "AMZN", "TSLA") //Contains stock symbols
      val sides = Array("BUY", "SELL")

      // Generate 100,000 trades
      for (i <- 1 to 100000) {

        val tradeId = f"TRD$i%05d"             //Unique trade ID
        val symbol = symbols((i - 1) % symbols.length)
        val quantity = (i % 100) + 1
        val price = 100.0 + (i % 500)
        val side = sides((i - 1) % sides.length)
        val status = "NEW"

        writer.println(                    //Writes each trade as a CSV row
          s"$tradeId,$symbol,$quantity,$price,$side,$status"
        )
      }

      println("CSV file generated successfully!")
      println("Total trades generated: 100000")
      println("File location: " + file.getAbsolutePath)

    } finally {
      writer.close()
    }
  }
}
/*
CSV file generated successfully!
Total trades generated: 100000
File location: C:\Users\Bhargavi Gatati\Desktop\Projects\TradeProcessing\trades.csv

Important: This step only generates the CSV. It does not publish anything to AMPS or insert anything into SQL Server yet.
 */