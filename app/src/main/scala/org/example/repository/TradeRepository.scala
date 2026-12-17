package org.example.repository

import org.example.config.DatabaseConfig
import org.example.model.Trade

import java.sql.SQLException
import scala.util.Using                 //Using automatically closes resources such as database connections and prepared statements, even if an exception occurs.

object TradeRepository {

  def insertTrade(trade: Trade): Int = {

    val connection = DatabaseConfig.getConnection()

    Using.resource(connection) { conn =>         //It automatically closes the database connection when its block finishes.

      val query = "INSERT INTO Trades1 (tradeId, symbol, quantity, price, side, status) VALUES (?, ?, ?, ?, ?, ?)"

      Using.resource(conn.prepareStatement(query)) { statement =>       //- Creates a PreparedStatement and automatically closes when block finishes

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
/*
def insertTrade(trade: Trade): Unit = {
  // Prepare SQL INSERT statement
  // Set trade values
  // Execute the insert
}
 */
//JDBC's executeUpdate() returns the number of affected rows.
//- 1 = One row inserted successfully.
//- Otherwise = Insertion did not produce the expected result.