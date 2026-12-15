package org.example.model

case class TradeResponse(tradeId: String,
                         status: String,
                         message: String)






/*This case class represents the result of processing a trade. We'll use it to prepare JSON responses with Jackson.
It contains the trade ID, processing status and a descriptive message.
tradeId: String – Identifies which trade was processed. Example: tradeId: TRD10002
- status: String – Stores the processing result, such as SUCCESS, REJECTED, DUPLICATE or FAILED.
- message: String – Explains the result. message: Trade inserted successfully

TradeResponse(
  "TRD10004",
  "SUCCESS",
  "Trade inserted successfully"
)
Output: TradeResponse(TRD10004,SUCCESS,Trade inserted successfully)
 */