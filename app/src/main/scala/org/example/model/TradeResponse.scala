package org.example.model

case class TradeResponse(tradeId: String,
                         status: String,
                         message: String)
//This case class represents the result of processing a trade.
//We'll use it to prepare JSON responses with Jackson.
//Example:
//tradeId: TRD10002
//status: SUCCESS
//message: Trade inserted successfully