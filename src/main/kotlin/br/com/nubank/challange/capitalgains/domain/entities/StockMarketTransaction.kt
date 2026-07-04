package br.com.nubank.challange.capitalgains.domain.entities

import org.javamoney.moneta.Money

data class StockMarketTransaction(
    val operationType: OperationType,
    val unitCost: Money,
    val quantity: Long
)
