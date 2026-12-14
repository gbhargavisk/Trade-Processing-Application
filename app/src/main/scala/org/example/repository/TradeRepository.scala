
package org.example.repository

import org.example.config.DatabaseConfig //Imports the class that provides our SQL Server connection.
import org.example.model.Trade          //Allows this repository to receive Trade objects.
import scala.util.Using                 //Using automatically closes resources such as database connections and prepared statements, even if an exception occurs.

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

        statement.executeUpdate()      //Executes the INSERT statement in SQL Server. It returns the number of rows affected. If one row is inserted, it returns 1.
      }
    }
  }
}
//JDBC's executeUpdate() returns the number of affected rows.
//- 1 = One row inserted successfully.
//- Otherwise = Insertion did not produce the expected result.