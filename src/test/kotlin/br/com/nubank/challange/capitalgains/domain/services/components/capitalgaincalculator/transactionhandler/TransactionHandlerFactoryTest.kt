package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.domain.entities.OperationType
import java.math.BigDecimal
import kotlin.test.assertEquals
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Test

class TransactionHandlerFactoryTest {

    @Test
    fun `When operation type is buy than transaction handler should be a instance of BuyTransactionHandler`() {
        val handler = TransactionHandlerFactory.create(
            operationType = OperationType.BUY,
            currentUnitPrice = Money.of(BigDecimal("20.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            quantity = 100,
            accumulatedLoss = Money.of(BigDecimal("175.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )
        assertEquals(BuyTransactionHandler::class, handler::class)
    }

    @Test
    fun `When operation type is sell than transaction handler should be a instance of SellTransactionHandler`() {
        val handler = TransactionHandlerFactory.create(
            operationType = OperationType.SELL,
            currentUnitPrice = Money.of(BigDecimal("20.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            quantity = 100,
            accumulatedLoss = Money.of(BigDecimal("175.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )
        assertEquals(SellTransactionHandler::class, handler::class)
    }
}
