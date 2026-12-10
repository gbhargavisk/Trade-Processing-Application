package org.example.service

import org.example.model.{Trade, TradeResponse}
import org.example.repository.TradeRepository

object TradeService {

  def processTrade(trade: Trade): TradeResponse = {

    val validationResult = TradeValidator.validate(trade)

    validationResult match {

      case Right(validTrade) =>
        val result = TradeRepository.insertTrade(validTrade)

        if (result == 1) {
          TradeResponse(
            trade.tradeId,
            "SUCCESS",
            "Trade inserted successfully"
          )
        } else {
          TradeResponse(
            trade.tradeId,
            "FAILED",
            "Trade insertion failed"
          )
        }

      case Left(errorMessage) =>
        TradeResponse(
          trade.tradeId,
          "REJECTED",
          errorMessage
        )
    }
  }
}
//We have three response statuses:
//- SUCCESS – Trade inserted.
//- REJECTED – Trade failed validation.
//- FAILED – Insertion did not succeed.