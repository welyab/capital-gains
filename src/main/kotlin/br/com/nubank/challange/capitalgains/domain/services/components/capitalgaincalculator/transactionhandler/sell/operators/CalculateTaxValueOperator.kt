package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.operators

import br.com.nubank.challange.capitalgains.commons.exts.times
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellContext
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell.SellStepOperator

class CalculateTaxValueOperator : SellStepOperator {

    override fun proceed(ctx: SellContext): SellContext {
        val tax = if (
            ctx.operationNetGainBeforeTaxValue.isPositive
            && ctx.operationTotalSellValue > ctx.configuration.taxThreshold
        ) {
            ctx.operationNetGainBeforeTaxValue * ctx.configuration.taxRate
        } else {
            ctx.configuration.zero
        }
        return ctx.copy(
            operationTaxValue = tax
        )
    }
}
