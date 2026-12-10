package org.example.service

import org.example.model.Trade

object TradeValidator {
  def validate(trade: Trade): Either[String, Trade] = {

    if (trade.tradeId.trim.isEmpty) {
      Left("Trade ID cannot be empty")
    }
    else if (trade.symbol.trim.isEmpty) {
      Left("Symbol cannot be empty")
    }
    else if (trade.quantity <= 0) {
      Left("Quantity must be greater than zero")
    }
    else if (trade.price <= 0) {
      Left("Price must be greater than zero")
    }
    else if (trade.side != "BUY" && trade.side != "SELL") {
      Left("Side must be BUY or SELL")
    }
    else if (trade.status != "NEW") {
      Left("Status must be NEW")
    }
    else {
      Right(trade)
    }
  }
}
//Important: Duplicate trade ID checking will be handled separately when we connect SQL Server. The database will help us prevent duplicate records.
// We are using Either.
//- Left represents validation failure and contains the error message.
//- Right represents successful validation and contains the valid Trade.