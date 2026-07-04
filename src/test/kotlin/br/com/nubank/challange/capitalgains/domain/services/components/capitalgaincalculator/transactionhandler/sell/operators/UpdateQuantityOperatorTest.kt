package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.factories.SellContextFactory
import kotlin.test.assertEquals
import org.junit.jupiter.api.Test

class UpdateQuantityOperatorTest {

    @Test
    fun `The stock shares balance should be updated after a sell operation by subtracting sell value`() {
        val quantityBeforeOperation = 400L
        val operationSellQuantity = 300L
        val createdSellContext = UpdateQuantityOperator()
            .proceed(
                SellContextFactory.create(
                    quantityBeforeOperation = quantityBeforeOperation,
                    operationSellQuantity = operationSellQuantity
                )
            )
        assertEquals(
            quantityBeforeOperation - operationSellQuantity,
            createdSellContext.quantityAfterOperation
        )
    }
}
