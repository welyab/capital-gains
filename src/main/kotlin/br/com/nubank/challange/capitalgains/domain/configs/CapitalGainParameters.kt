package br.com.nubank.challange.capitalgains.domain.configs

import java.math.BigDecimal
import java.math.RoundingMode
import javax.money.CurrencyUnit
import javax.money.Monetary
import javax.money.MonetaryRounding
import javax.money.RoundingQueryBuilder
import org.javamoney.moneta.Money

data class CapitalGainParameters private constructor(
    val currencyUnit: CurrencyUnit,
    val taxThreshold: Money,
    val taxRate: BigDecimal,
    val scale: Int,
    val roundingMode: RoundingMode,
    val monetaryRound: MonetaryRounding
) {
    val zero: Money = Money.of(BigDecimal.ZERO, currencyUnit)

    companion object {
        private val currencyUnitBrl = Monetary.getCurrency("BRL")

        private const val DEFAULT_SCALE = 2
        private val DEFAULT_ROUND_MODE = RoundingMode.UP

        val DEFAULT_PARAMETERS = CapitalGainParameters(
            currencyUnit = currencyUnitBrl,
            taxThreshold = Money.of(BigDecimal("20000.00"), currencyUnitBrl),
            taxRate = BigDecimal("0.2"),
            scale = DEFAULT_SCALE,
            roundingMode = DEFAULT_ROUND_MODE,
            monetaryRound = Monetary.getRounding(
                RoundingQueryBuilder.of().setScale(DEFAULT_SCALE).set(DEFAULT_ROUND_MODE).build()
            )
        )
    }
}
