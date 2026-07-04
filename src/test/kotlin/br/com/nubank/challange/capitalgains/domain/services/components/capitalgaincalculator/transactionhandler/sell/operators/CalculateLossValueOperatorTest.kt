package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.commons.exts.minus
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.factories.SellContextFactory
import java.math.BigDecimal
import kotlin.test.assertEquals
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Test

class CalculateLossValueOperatorTest {

    @Test
    fun `Loss after operation should previous loss plus gross gain value`() {
        val lossValueBeforeOperation = Money.of(
            BigDecimal(("300.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val operationGrossGainValue = Money.of(
            BigDecimal(("100.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val createdSellContext = CalculateLossValueOperator()
            .proceed(
                SellContextFactory.create(
                    lossValueBeforeOperation = lossValueBeforeOperation,
                    operationGrossGainValue = operationGrossGainValue
                )
            )
        assertEquals(
            lossValueBeforeOperation - operationGrossGainValue,
            createdSellContext.lossValueAfterOperation
        )
    }

    @Test
    fun `Loss after operation should be zero when gross gain is greater than loss`() {
        val lossValueBeforeOperation = Money.of(
            BigDecimal(("300.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val operationGrossGainValue = Money.of(
            BigDecimal(("400.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val createdSellContext = CalculateLossValueOperator()
            .proceed(
                SellContextFactory.create(
                    lossValueBeforeOperation = lossValueBeforeOperation,
                    operationGrossGainValue = operationGrossGainValue
                )
            )
        assertEquals(
            CapitalGainParameters.DEFAULT_PARAMETERS.zero,
            createdSellContext.lossValueAfterOperation
        )
    }
}
