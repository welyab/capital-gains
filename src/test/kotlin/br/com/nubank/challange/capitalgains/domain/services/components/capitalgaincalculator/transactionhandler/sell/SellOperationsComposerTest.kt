package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell

import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateGrossGainValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateLossValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateNetGainValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateTaxValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateTotalBuyValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.CalculateTotalSellValueOperator
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators.UpdateQuantityOperator
import kotlin.test.assertEquals
import org.junit.jupiter.api.Test

class SellOperationsComposerTest {

    @Test
    fun `Sell arithmetic operations should occur in expected ordering`() {
        val expectedOrdering = listOf(
            CalculateTotalSellValueOperator::class,
            CalculateTotalBuyValueOperator::class,
            UpdateQuantityOperator::class,
            CalculateGrossGainValueOperator::class,
            CalculateNetGainValueOperator::class,
            CalculateLossValueOperator::class,
            CalculateTaxValueOperator::class
        )

        assertEquals(
            expectedOrdering.size,
            SellOperationsComposer.sellOperationsPipeLine.size
        )

        expectedOrdering.forEachIndexed { index, kClass ->
            assertEquals(kClass, SellOperationsComposer.sellOperationsPipeLine[index]::class)
        }
    }
}
