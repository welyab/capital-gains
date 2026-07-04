package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.commons.exts.minus
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellStepOperator
import br.com.nubank.challange.capitalgains.factories.SellContextFactory
import java.math.BigDecimal
import kotlin.test.assertEquals
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Test

class CalculateNetGainValueOperatorTest {

    @Test
    fun `Net gain value before tax should be difference between gross gain and loss before operation`() {
        val operationGrossGainValue = Money.of(
            BigDecimal(("300.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val lossValueBeforeOperation = Money.of(
            BigDecimal(("100.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val createdSellContext = CalculateNetGainValueOperator()
            .proceed(
                SellContextFactory.create(
                    operationGrossGainValue = operationGrossGainValue,
                    lossValueBeforeOperation = lossValueBeforeOperation
                )
            )
        assertEquals(
            operationGrossGainValue - lossValueBeforeOperation,
            createdSellContext.operationNetGainBeforeTaxValue
        )
    }

    @Test
    fun `Net gain value before tax should be zero when loss is greater than gain`() {
        val operationGrossGainValue = Money.of(
            BigDecimal(("300.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val lossValueBeforeOperation = Money.of(
            BigDecimal(("400.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val createdSellContext = CalculateNetGainValueOperator()
            .proceed(
                SellContextFactory.create(
                    operationGrossGainValue = operationGrossGainValue,
                    lossValueBeforeOperation = lossValueBeforeOperation
                )
            )
        assertEquals(
            CapitalGainParameters.DEFAULT_PARAMETERS.zero,
            createdSellContext.operationNetGainBeforeTaxValue
        )
    }
}
