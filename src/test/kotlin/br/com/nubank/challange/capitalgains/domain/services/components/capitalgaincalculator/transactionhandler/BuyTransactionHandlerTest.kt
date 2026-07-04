package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import java.math.BigDecimal
import kotlin.test.assertEquals
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Test

class BuyTransactionHandlerTest {

    @Test
    fun `A buy operation should update shares value and quantity`() {
        val handler = BuyTransactionHandler(
            currentUnitPrice = Money.of(BigDecimal("10.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            quantity = 15,
            accumulatedLoss = Money.of(BigDecimal("175.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )

        val operationResults = handler.getOperationResultsFor(
            operationUnitPrice = Money.of(BigDecimal("30.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationQuantity = 17
        )

        assertEquals(
            Money.of(BigDecimal("20.63"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationResults.currentUnitPrice
        )
        assertEquals(
            32,
            operationResults.quantity
        )
        assertEquals(
            Money.of(BigDecimal("175.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationResults.accumulatedLoss
        )
        assertEquals(
            Money.of(BigDecimal("0.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            operationResults.tax
        )
    }
}
