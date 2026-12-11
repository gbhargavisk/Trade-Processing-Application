
package org.example.repository

import org.example.config.DatabaseConfig
import org.example.model.Trade
import scala.util.Using

object TradeRepository {

  def insertTrade(trade: Trade): Int = {

    val connection = DatabaseConfig.getConnection()

    Using.resource(connection) { conn =>

      val query =
        "INSERT INTO Trades (tradeId, symbol, quantity, price, side, status) VALUES (?, ?, ?, ?, ?, ?)"

      Using.resource(conn.prepareStatement(query)) { statement =>

        statement.setString(1, trade.tradeId)
        statement.setString(2, trade.symbol)
        statement.setInt(3, trade.quantity)
        statement.setDouble(4, trade.price)
        statement.setString(5, trade.side)
        statement.setString(6, trade.status)

        statement.executeUpdate()
      }
    }
  }
}