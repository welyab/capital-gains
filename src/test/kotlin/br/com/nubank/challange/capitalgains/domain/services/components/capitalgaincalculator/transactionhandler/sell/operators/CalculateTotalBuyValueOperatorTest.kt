package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.commons.exts.times
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.factories.SellContextFactory
import java.math.BigDecimal
import kotlin.test.assertEquals
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Test

class CalculateTotalBuyValueOperatorTest {

    @Test
    fun `Total buy value considered in na sell operation should be unit price times operation sell quantity`() {
        val unitPriceBeforeOperation = Money.of(
            BigDecimal(("400.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val operationSellQuantity = 300L
        val createdSellContext = CalculateTotalBuyValueOperator()
            .proceed(
                SellContextFactory.create(
                    unitPriceBeforeOperation = unitPriceBeforeOperation,
                    operationSellQuantity = operationSellQuantity
                )
            )
        assertEquals(
            unitPriceBeforeOperation * operationSellQuantity,
            createdSellContext.totalBuyValue
        )
    }
}
