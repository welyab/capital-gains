package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.commons.exts.times
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellContext
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellStepOperator

class CalculateTotalBuyValueOperator : SellStepOperator {

    override fun proceed(ctx: SellContext): SellContext {
        return ctx.copy(
            totalBuyValue = ctx.unitPriceBeforeOperation * ctx.operationSellQuantity,
        )
    }
}
