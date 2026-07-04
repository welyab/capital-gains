package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import org.javamoney.moneta.Money

abstract class TransactionHandler(
    val currentUnitPrice: Money,
    val quantity: Long,
    val accumulatedLoss: Money,
    val capitalGainParameters: CapitalGainParameters
) {
    abstract fun getOperationResultsFor(
        operationUnitPrice: Money,
        operationQuantity: Long
    ): OperationResults
}
