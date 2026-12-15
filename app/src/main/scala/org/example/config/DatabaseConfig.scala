package org.example.config

import java.sql.{Connection, DriverManager}

object DatabaseConfig {     //DatabaseConfig provides the SQL Server connection.

  private val url =
    "jdbc:sqlserver://localhost;instanceName=SQLEXPRESS;databaseName=TradeDB;encrypt=true;trustServerCertificate=true"

  private val username = "tradeapp"          //These are the SQL Server login credentials
  private val password = "bhar"

  def getConnection(): Connection = {
    DriverManager.getConnection(url, username, password)
  }
}


//Whenever another part of our application calls getConnection(), it attempts to establish a database connection and returns a JDBC Connection object.