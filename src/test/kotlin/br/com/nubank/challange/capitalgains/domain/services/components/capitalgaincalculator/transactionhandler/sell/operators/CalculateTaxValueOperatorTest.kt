package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.commons.exts.times
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.factories.SellContextFactory
import java.math.BigDecimal
import kotlin.test.assertEquals
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Test

class CalculateTaxValueOperatorTest {

    @Test
    fun `Tax should be charged only when there is a positive net gain value before tax`() {
        val operationNetGainBeforeTaxValue = Money.of(
            BigDecimal(("0.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val createdSellContext = CalculateTaxValueOperator()
            .proceed(
                SellContextFactory.create(
                    operationNetGainBeforeTaxValue = operationNetGainBeforeTaxValue
                )
            )
        assertEquals(
            CapitalGainParameters.DEFAULT_PARAMETERS.zero,
            createdSellContext.operationTaxValue
        )
    }

    @Test
    fun `Tax should be charged only when there total operation value is greater than a threshold`() {
        val operationNetGainBeforeTaxValue = Money.of(
            BigDecimal(("2000.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val operationTotalSellValue = Money.of(
            BigDecimal(("30000.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val createdSellContext = CalculateTaxValueOperator()
            .proceed(
                SellContextFactory.create(
                    operationNetGainBeforeTaxValue = operationNetGainBeforeTaxValue,
                    operationTotalSellValue = operationTotalSellValue
                )
            )
        assertEquals(
            operationNetGainBeforeTaxValue * CapitalGainParameters.DEFAULT_PARAMETERS.taxRate,
            createdSellContext.operationTaxValue
        )
    }

    @Test
    fun `Tax should not be charged if total operation value is less or equals than a threshold`() {
        val operationNetGainBeforeTaxValue = Money.of(
            BigDecimal(("2000.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val operationTotalSellValue = Money.of(
            BigDecimal(("20000.00")),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
        val createdSellContext = CalculateTaxValueOperator()
            .proceed(
                SellContextFactory.create(
                    operationNetGainBeforeTaxValue = operationNetGainBeforeTaxValue,
                    operationTotalSellValue = operationTotalSellValue
                )
            )
        assertEquals(
            CapitalGainParameters.DEFAULT_PARAMETERS.zero,
            createdSellContext.operationTaxValue
        )
    }
}
