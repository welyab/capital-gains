package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.commons.exts.minus
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellContext
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellStepOperator

class CalculateGrossGainValueOperator : SellStepOperator {
    override fun proceed(ctx: SellContext): SellContext {
        return ctx.copy(
            operationGrossGainValue = ctx.operationTotalSellValue - ctx.totalBuyValue,
        )
    }
}
