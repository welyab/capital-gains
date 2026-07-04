package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import java.math.BigDecimal
import kotlin.test.assertEquals
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Test

class SellTransactionHandlerTest {

    @Test
    fun `A sell operation should generate tax when net gain value is positive and total operation is greater than 20000`() {
        val handler = SellTransactionHandler(
            currentUnitPrice = Money.of(BigDecimal("500.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            quantity = 1000,
            accumulatedLoss = Money.of(BigDecimal("50000.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )

        val operationResults = handler.getOperationResultsFor(
            operationUnitPrice = Money.of(BigDecimal("600.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationQuantity = 1000
        )

        assertEquals(
            Money.of(BigDecimal("500.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationResults.currentUnitPrice
        )
        assertEquals(
            0,
            operationResults.quantity
        )
        assertEquals(
            Money.of(BigDecimal("0.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationResults.accumulatedLoss
        )
        assertEquals(
            Money.of(BigDecimal("10000.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationResults.tax
        )
    }

    @Test
    fun `A sell operation should not generate tax when net gain value minus previous loss is not positive`() {
        val handler = SellTransactionHandler(
            currentUnitPrice = Money.of(BigDecimal("500.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            quantity = 1000,
            accumulatedLoss = Money.of(BigDecimal("110000.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )

        val operationResults = handler.getOperationResultsFor(
            operationUnitPrice = Money.of(BigDecimal("600.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationQuantity = 1000
        )

        assertEquals(
            Money.of(BigDecimal("500.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationResults.currentUnitPrice
        )
        assertEquals(
            0,
            operationResults.quantity
        )
        assertEquals(
            Money.of(BigDecimal("10000.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationResults.accumulatedLoss
        )
        assertEquals(
            Money.of(BigDecimal("0.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationResults.tax
        )
    }
}
