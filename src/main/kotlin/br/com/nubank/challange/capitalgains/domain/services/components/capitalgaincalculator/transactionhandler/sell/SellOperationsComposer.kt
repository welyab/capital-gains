package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateGrossGainValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateNetGainValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateTaxValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateTotalBuyValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateTotalSellValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateLossValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.UpdateQuantityOperator
import org.javamoney.moneta.Money

class SellOperationsComposer {

    fun applyOperations(sellContext: SellContext): SellContext {
        var ctx = sellContext
        for (operator in sellOperationsPipeLine) {
            ctx = operator.proceed(ctx)
        }
        return ctx
    }

    companion object {
        val sellOperationsPipeLine = listOf(
            CalculateTotalSellValueOperator(),
            CalculateTotalBuyValueOperator(),
            UpdateQuantityOperator(),
            CalculateGrossGainValueOperator(),
            CalculateNetGainValueOperator(),
            CalculateLossValueOperator(),
            CalculateTaxValueOperator()
        )

        @Suppress("LongParameterList")
        fun createSellContext(
            capitalGainParameters: CapitalGainParameters,
            unitPriceBeforeOperation: Money,
            quantityBeforeOperation: Long,
            accumulatedLossBeforeOperation: Money,
            operationUnitPrice: Money,
            operationSellQuantity: Long
        ) = SellContext(
            configuration = capitalGainParameters,
            unitPriceBeforeOperation = unitPriceBeforeOperation,
            quantityBeforeOperation = quantityBeforeOperation,
            quantityAfterOperation = 0,
            lossValueBeforeOperation = accumulatedLossBeforeOperation,
            lossValueAfterOperation = capitalGainParameters.zero,
            totalBuyValue = capitalGainParameters.zero,
            operationSellUnitPrice = operationUnitPrice,
            operationSellQuantity = operationSellQuantity,
            operationTotalSellValue = capitalGainParameters.zero,
            operationGrossGainValue = capitalGainParameters.zero,
            operationNetGainBeforeTaxValue = capitalGainParameters.zero,
            operationTaxValue = capitalGainParameters.zero
        )
    }
}
