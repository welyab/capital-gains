package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler

import org.javamoney.moneta.Money

data class OperationResults(
    val currentUnitPrice: Money,
    val quantity: Long,
    val accumulatedLoss: Money,
    val tax: Money
)
