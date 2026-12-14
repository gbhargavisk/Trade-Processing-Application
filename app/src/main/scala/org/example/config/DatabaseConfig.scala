package org.example.config

import java.sql.{Connection, DriverManager}

object DatabaseConfig {     //DatabaseConfig provides the SQL Server connection.

  private val url =
    "jdbc:sqlserver://localhost;instanceName=SQLEXPRESS;databaseName=TradeDB;encrypt=true;trustServerCertificate=true"

  private val username = "tradeapp"
  private val password = "bhar"

  def getConnection(): Connection = {
    DriverManager.getConnection(url, username, password)
  }
}

//localhost: SQL server is running on our computer, SQLEXPRESS: My SQL Server instance, 1433 SQL Servers commonly used default TCP port
//TradeDB- our database name, integratedSecurity=true- uses windows authentication

//Whenever another part of our application calls getConnection(), it attempts to establish a database connection and returns a JDBC Connection object.