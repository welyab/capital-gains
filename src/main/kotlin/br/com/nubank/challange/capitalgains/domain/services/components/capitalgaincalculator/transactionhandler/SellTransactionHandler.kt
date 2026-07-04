package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellOperationsComposer
import org.javamoney.moneta.Money

class SellTransactionHandler(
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
        return SellOperationsComposer()
            .applyOperations(
                SellOperationsComposer.createSellContext(
                    capitalGainParameters = capitalGainParameters,
                    unitPriceBeforeOperation = currentUnitPrice,
                    quantityBeforeOperation = quantity,
                    accumulatedLossBeforeOperation = accumulatedLoss,
                    operationUnitPrice = operationUnitPrice,
                    operationSellQuantity = operationQuantity
                )
            ).let { sellContext ->
                OperationResults(
                    currentUnitPrice = sellContext.unitPriceBeforeOperation,
                    quantity = sellContext.quantityAfterOperation,
                    accumulatedLoss = sellContext.lossValueAfterOperation,
                    tax = sellContext.operationTaxValue
                )
            }
    }
}
