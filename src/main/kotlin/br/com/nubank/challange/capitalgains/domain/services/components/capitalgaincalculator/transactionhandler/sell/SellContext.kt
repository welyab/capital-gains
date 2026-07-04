package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import org.javamoney.moneta.Money

data class SellContext(
    val configuration: CapitalGainParameters,
    val unitPriceBeforeOperation: Money,
    val quantityBeforeOperation: Long,
    val quantityAfterOperation: Long,
    val lossValueBeforeOperation: Money,
    val lossValueAfterOperation: Money,
    val totalBuyValue: Money,
    val operationSellUnitPrice: Money,
    val operationSellQuantity: Long,
    val operationTotalSellValue: Money,
    val operationGrossGainValue: Money,
    val operationNetGainBeforeTaxValue: Money,
    val operationTaxValue: Money
)
