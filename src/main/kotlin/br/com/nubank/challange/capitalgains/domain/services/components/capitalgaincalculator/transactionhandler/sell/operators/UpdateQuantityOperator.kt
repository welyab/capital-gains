package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellContext
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellStepOperator

class UpdateQuantityOperator : SellStepOperator {

    override fun proceed(ctx: SellContext): SellContext {
        return ctx.copy(
            quantityAfterOperation = ctx.quantityBeforeOperation - ctx.operationSellQuantity
        )
    }
}
