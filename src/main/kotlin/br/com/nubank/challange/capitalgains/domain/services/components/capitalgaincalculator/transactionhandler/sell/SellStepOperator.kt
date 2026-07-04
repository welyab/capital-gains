package br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.transactionhandler.sell

interface SellStepOperator {
    fun proceed(ctx: SellContext): SellContext
}
