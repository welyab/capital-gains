package br.com.nubank.challange.capitalgains.application.jsonparser.dto

import br.com.nubank.challange.capitalgains.domain.entities.StockMarketTransaction

data class StockMarketTransactionItem(
    val stockMarketTransaction: StockMarketTransaction,
    val position: Position
)
