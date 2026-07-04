package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.domain.entities.OperationType.BUY
import br.com.nubank.challange.capitalgains.domain.entities.OperationType.SELL
import br.com.nubank.challange.capitalgains.domain.entities.StockMarketTransaction
import br.com.nubank.challange.capitalgains.domain.entities.Tax
import java.math.BigDecimal
import javax.money.Monetary
import kotlin.test.assertEquals
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class CapitalGainCalculatorTest {

    @Test
    fun `Case #1`() {
        val currency = Monetary.getCurrency("BRL")
        val operations = listOf(
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("10.00"), currency),
                quantity = 100
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("15.00"), currency),
                quantity = 50
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("15.00"), currency),
                quantity = 50
            )
        )

        val calculator = CapitalGainCalculator(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )
        val calculatedTaxes = operations.map { calculator.updateWithTransaction(it) }

        val expectedTaxes = listOf(
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            )
        )

        Assertions.assertIterableEquals(expectedTaxes, calculatedTaxes)
    }

    @Test
    fun `Case #2`() {
        val currency = Monetary.getCurrency("BRL")
        val operations = listOf(
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("10.00"), currency),
                quantity = 10000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("20.00"), currency),
                quantity = 5000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("5.00"), currency),
                quantity = 5000
            )
        )

        val calculator = CapitalGainCalculator(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )

        val calculatedTaxes = operations.map {
            calculator.updateWithTransaction(it)
        }

        val expectedTaxes = listOf(
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("10000.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            )
        )

        Assertions.assertIterableEquals(
            expectedTaxes,
            calculatedTaxes
        )
    }

    @Test
    fun `Case #1#2`() {
        val currency = Monetary.getCurrency("BRL")
        val operations = listOf(
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("10.00"), currency),
                quantity = 100
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("15.00"), currency),
                quantity = 50
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("15.00"), currency),
                quantity = 50
            )
        )

        val calculator = CapitalGainCalculator(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )
        val calculatedTaxes = operations.map { calculator.updateWithTransaction(it) }

        val expectedTaxes = listOf(
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            )
        )

        Assertions.assertIterableEquals(expectedTaxes, calculatedTaxes)
    }

    @Test
    fun `Case #3`() {
        val currency = Monetary.getCurrency("BRL")
        val operations = listOf(
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("10.00"), currency),
                quantity = 10000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("5.00"), currency),
                quantity = 5000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("20.00"), currency),
                quantity = 3000
            )
        )

        val calculator = CapitalGainCalculator(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )

        val calculatedTaxes = operations.map {
            calculator.updateWithTransaction(it)
        }

        val expectedTaxes = listOf(
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("1000.00"), currency)
            )
        )

        Assertions.assertIterableEquals(
            expectedTaxes,
            calculatedTaxes
        )
    }

    @Test
    fun `Case #4`() {
        val currency = Monetary.getCurrency("BRL")
        val operations = listOf(
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("10.00"), currency),
                quantity = 10000
            ),
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("25.00"), currency),
                quantity = 5000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("15.00"), currency),
                quantity = 10000
            )
        )

        val calculator = CapitalGainCalculator(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )

        val calculatedTaxes = operations.map {
            calculator.updateWithTransaction(it)
        }

        val expectedTaxes = listOf(
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            )
        )

        Assertions.assertIterableEquals(
            expectedTaxes,
            calculatedTaxes
        )
    }

    @Test
    fun `Case #5`() {
        val currency = Monetary.getCurrency("BRL")
        val operations = listOf(
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("10.00"), currency),
                quantity = 10000
            ),
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("25.00"), currency),
                quantity = 5000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("15.00"), currency),
                quantity = 10000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("25.00"), currency),
                quantity = 5000
            )
        )

        val calculator = CapitalGainCalculator(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )

        val calculatedTaxes = operations.map {
            calculator.updateWithTransaction(it)
        }

        val expectedTaxes = listOf(
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("10000.00"), currency)
            )
        )

        Assertions.assertIterableEquals(
            expectedTaxes,
            calculatedTaxes
        )
    }

    @Test
    fun `Case #6`() {
        val currency = Monetary.getCurrency("BRL")
        val operations = listOf(
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("10.00"), currency),
                quantity = 10000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("2.00"), currency),
                quantity = 5000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("20.00"), currency),
                quantity = 2000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("20.00"), currency),
                quantity = 2000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("25.00"), currency),
                quantity = 1000
            )
        )

        val calculator = CapitalGainCalculator(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )

        val calculatedTaxes = operations.map {
            calculator.updateWithTransaction(it)
        }

        val expectedTaxes = listOf(
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("3000.00"), currency)
            )
        )

        Assertions.assertIterableEquals(
            expectedTaxes,
            calculatedTaxes
        )
    }

    @Test
    fun `Case #7`() {
        val currency = Monetary.getCurrency("BRL")
        val operations = listOf(
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("10.00"), currency),
                quantity = 10000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("2.00"), currency),
                quantity = 5000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("20.00"), currency),
                quantity = 2000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("20.00"), currency),
                quantity = 2000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("25.00"), currency),
                quantity = 1000
            ),
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("20.00"), currency),
                quantity = 10000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("15.00"), currency),
                quantity = 5000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("30.00"), currency),
                quantity = 4350
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("30.00"), currency),
                quantity = 650
            )
        )

        val calculator = CapitalGainCalculator(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )

        val calculatedTaxes = operations.map {
            calculator.updateWithTransaction(it)
        }

        val expectedTaxes = listOf(
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("3000.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("3700.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            )
        )

        Assertions.assertIterableEquals(
            expectedTaxes,
            calculatedTaxes
        )
    }

    @Test
    fun `Case #8`() {
        val currency = Monetary.getCurrency("BRL")
        val operations = listOf(
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("10.00"), currency),
                quantity = 10000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("50.00"), currency),
                quantity = 10000
            ),
            StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("20.00"), currency),
                quantity = 10000
            ),
            StockMarketTransaction(
                operationType = SELL,
                unitCost = Money.of(BigDecimal("50.00"), currency),
                quantity = 10000
            )
        )

        val calculator = CapitalGainCalculator(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )

        val calculatedTaxes = operations.map {
            calculator.updateWithTransaction(it)
        }

        val expectedTaxes = listOf(
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("80000.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("0.00"), currency)
            ),
            Tax(
                value = Money.of(BigDecimal("60000.00"), currency)
            )
        )

        Assertions.assertIterableEquals(
            expectedTaxes,
            calculatedTaxes
        )
    }

    @Test
    fun `Capital gain calculator should be initialized with values set no zero`() {
        val calculator = CapitalGainCalculator(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )
        assertEquals(CapitalGainParameters.DEFAULT_PARAMETERS.zero, calculator.getCurrentUnitPrice())
        assertEquals(CapitalGainParameters.DEFAULT_PARAMETERS.zero, calculator.getAccumulatedLoss())
        assertEquals(0L, calculator.getQuantity())
    }

    @Test
    fun `Capital gain calculator should be cleared after a call to method clear`() {
        val calculator = CapitalGainCalculator(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS
        )

        calculator.updateWithTransaction(
            stockMarketTransaction = StockMarketTransaction(
                operationType = BUY,
                unitCost = Money.of(BigDecimal("10.00"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
                quantity = 100
            )
        )

        calculator.clear()

        assertEquals(CapitalGainParameters.DEFAULT_PARAMETERS.zero, calculator.getCurrentUnitPrice())
        assertEquals(CapitalGainParameters.DEFAULT_PARAMETERS.zero, calculator.getAccumulatedLoss())
        assertEquals(0L, calculator.getQuantity())
    }
}
