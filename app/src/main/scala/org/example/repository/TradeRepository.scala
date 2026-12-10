package org.example.repository

import org.example.config.DatabaseConfig
import org.example.model.Trade

object TradeRepository {
  def insertTrade(trade: Trade): Int = {

    val connection = DatabaseConfig.getConnection()

    val query =
      "INSERT INTO Trades (tradeId, symbol, quantity, price, side, status) VALUES (?, ?, ?, ?, ?, ?)"

    val statement = connection.prepareStatement(query)

    statement.setString(1, trade.tradeId)
    statement.setString(2, trade.symbol)
    statement.setInt(3, trade.quantity)
    statement.setDouble(4, trade.price)
    statement.setString(5, trade.side)
    statement.setString(6, trade.status)

    val result = statement.executeUpdate()

    statement.close()
    connection.close()

    result
  }
}
//We're creating a trade in Scala and passing it to TradeRepository. The repository should insert it into the SQL Server Trades table.
//Run App.scala and share the output.