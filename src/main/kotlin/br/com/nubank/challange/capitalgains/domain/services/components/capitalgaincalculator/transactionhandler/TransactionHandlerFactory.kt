package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler

import br.com.nubank.challange.capitalgains.domain.entities.OperationType
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import org.javamoney.moneta.Money

object TransactionHandlerFactory {

    fun create(
        operationType: OperationType,
        currentUnitPrice: Money,
        quantity: Long,
        accumulatedLoss: Money,
        capitalGainParameters: CapitalGainParameters
    ): TransactionHandler {
        return when (operationType) {
            OperationType.SELL -> SellTransactionHandler(
                currentUnitPrice = currentUnitPrice,
                quantity = quantity,
                accumulatedLoss = accumulatedLoss,
                capitalGainParameters = capitalGainParameters
            )

            OperationType.BUY -> BuyTransactionHandler(
                currentUnitPrice = currentUnitPrice,
                quantity = quantity,
                accumulatedLoss = accumulatedLoss,
                capitalGainParameters = capitalGainParameters
            )
        }
    }
}
