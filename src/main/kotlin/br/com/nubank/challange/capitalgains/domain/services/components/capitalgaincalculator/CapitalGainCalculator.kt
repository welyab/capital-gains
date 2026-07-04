package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.domain.entities.Tax
import br.com.nubank.challange.capitalgains.domain.entities.StockMarketTransaction
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.TransactionHandlerFactory
import org.javamoney.moneta.Money

class CapitalGainCalculator(
    val capitalGainParameters: CapitalGainParameters
) {

    private var currentUnitPrice: Money = capitalGainParameters.zero
    private var quantity: Long = 0
    private var accumulatedLoss: Money = capitalGainParameters.zero

    fun getCurrentUnitPrice() = currentUnitPrice
    fun getQuantity() = quantity
    fun getAccumulatedLoss() = accumulatedLoss

    fun updateWithTransaction(
        stockMarketTransaction: StockMarketTransaction
    ): Tax {
        return TransactionHandlerFactory.create(
            operationType = stockMarketTransaction.operationType,
            currentUnitPrice = currentUnitPrice,
            quantity = quantity,
            accumulatedLoss = accumulatedLoss,
            capitalGainParameters = capitalGainParameters
        ).getOperationResultsFor(
            operationUnitPrice = stockMarketTransaction.unitCost,
            operationQuantity = stockMarketTransaction.quantity
        ).also { operationResults ->
            currentUnitPrice = operationResults.currentUnitPrice
            this.quantity = operationResults.quantity
            accumulatedLoss = operationResults.accumulatedLoss
        }.let { operationResults ->
            Tax(value = operationResults.tax)
        }
    }

    fun clear() {
        currentUnitPrice = capitalGainParameters.zero
        accumulatedLoss = capitalGainParameters.zero
        quantity = 0
    }
}
