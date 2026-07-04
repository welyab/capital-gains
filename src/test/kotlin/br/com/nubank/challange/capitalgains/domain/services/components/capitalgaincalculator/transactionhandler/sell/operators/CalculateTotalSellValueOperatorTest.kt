package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.commons.exts.times
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.factories.SellContextFactory
import java.math.BigDecimal
import kotlin.test.assertEquals
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Test

class CalculateTotalSellValueOperatorTest {

    @Test
    fun `Total operation sell value should be the sell unit price times the sell quantity`() {
        val operationSellUnitPrice = Money.of(
            BigDecimal(("400.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val operationSellQuantity = 300L
        val createdSellContext = CalculateTotalSellValueOperator()
            .proceed(
                SellContextFactory.create(
                    operationSellUnitPrice = operationSellUnitPrice,
                    operationSellQuantity = operationSellQuantity
                )
            )
        assertEquals(
            operationSellUnitPrice * operationSellQuantity,
            createdSellContext.operationTotalSellValue
        )
    }
}
