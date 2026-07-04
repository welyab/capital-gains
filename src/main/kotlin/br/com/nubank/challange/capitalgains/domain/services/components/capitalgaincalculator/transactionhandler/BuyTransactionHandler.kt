package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler

import br.com.nubank.challange.capitalgains.commons.exts.div
import br.com.nubank.challange.capitalgains.commons.exts.plus
import br.com.nubank.challange.capitalgains.commons.exts.times
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import org.javamoney.moneta.Money

class BuyTransactionHandler(
    currentUnitPrice: Money,
    quantity: Long,
    accumulatedLoss: Money,
    capitalGainParameters: CapitalGainParameters
) : TransactionHandler(
    currentUnitPrice = currentUnitPrice,
    quantity = quantity,
    accumulatedLoss = accumulatedLoss,
    capitalGainParameters = capitalGainParameters
) {

    override fun getOperationResultsFor(
        operationUnitPrice: Money,
        operationQuantity: Long
    ): OperationResults {
        val totalQuantity = this.quantity + operationQuantity
        val newUnitPrice = if (totalQuantity == 0L) {
            capitalGainParameters.zero
        } else {
            (currentUnitPrice * this.quantity + operationUnitPrice * operationQuantity) / totalQuantity
        }
        return OperationResults(
            currentUnitPrice = newUnitPrice,
            quantity = totalQuantity,
            accumulatedLoss = accumulatedLoss,
            tax = capitalGainParameters.zero
        )
    }
}
