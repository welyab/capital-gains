package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.commons.exts.minus
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.factories.SellContextFactory
import java.math.BigDecimal
import kotlin.test.assertEquals
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Test

class CalculateGrossGainValueOperatorTest {

    @Test
    fun `gross gain should be the difference between sell operation total value and buy total value`() {
        val operationTotalSellValue = Money.of(
            BigDecimal(("300.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val totalBuyValue = Money.of(
            BigDecimal(("100.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val createdSellContext = CalculateGrossGainValueOperator()
            .proceed(
                SellContextFactory.create(
                    operationTotalSellValue = operationTotalSellValue,
                    totalBuyValue = totalBuyValue
                )
            )
        assertEquals(
            operationTotalSellValue - totalBuyValue,
            createdSellContext.operationGrossGainValue
        )
    }
}
