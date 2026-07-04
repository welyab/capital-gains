package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.commons.exts.times
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellContext
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellStepOperator

class CalculateTotalSellValueOperator : SellStepOperator {

    override fun proceed(ctx: SellContext): SellContext {
        return ctx.copy(
            operationTotalSellValue = ctx.operationSellUnitPrice * ctx.operationSellQuantity
        )
    }
}
