package br.com.nubank.challange.capitalgains.factories

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters.Companion.DEFAULT_PARAMETERS
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellContext
import org.javamoney.moneta.Money

object SellContextFactory {
    fun create(
        configuration: CapitalGainParameters = DEFAULT_PARAMETERS,
        unitPriceBeforeOperation: Money = DEFAULT_PARAMETERS.zero,
        quantityBeforeOperation: Long = 0,
        quantityAfterOperation: Long = 0,
        lossValueBeforeOperation: Money = DEFAULT_PARAMETERS.zero,
        lossValueAfterOperation: Money = DEFAULT_PARAMETERS.zero,
        totalBuyValue: Money = DEFAULT_PARAMETERS.zero,
        operationSellUnitPrice: Money = DEFAULT_PARAMETERS.zero,
        operationSellQuantity: Long = 0,
        operationTotalSellValue: Money = DEFAULT_PARAMETERS.zero,
        operationGrossGainValue: Money = DEFAULT_PARAMETERS.zero,
        operationNetGainBeforeTaxValue: Money = DEFAULT_PARAMETERS.zero,
        operationTaxValue: Money = DEFAULT_PARAMETERS.zero
    ) = SellContext(
        configuration = configuration,
        unitPriceBeforeOperation = unitPriceBeforeOperation,
        quantityBeforeOperation = quantityBeforeOperation,
        quantityAfterOperation = quantityAfterOperation,
        lossValueBeforeOperation = lossValueBeforeOperation,
        lossValueAfterOperation = lossValueAfterOperation,
        totalBuyValue = totalBuyValue,
        operationSellUnitPrice = operationSellUnitPrice,
        operationSellQuantity = operationSellQuantity,
        operationTotalSellValue = operationTotalSellValue,
        operationGrossGainValue = operationGrossGainValue,
        operationNetGainBeforeTaxValue = operationNetGainBeforeTaxValue,
        operationTaxValue = operationTaxValue
    )
}
