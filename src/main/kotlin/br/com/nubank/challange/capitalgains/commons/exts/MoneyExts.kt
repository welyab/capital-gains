package br.com.nubank.challange.capitalgains.commons.exts

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import java.math.BigDecimal
import org.javamoney.moneta.Money

operator fun Money.plus(other: Money): Money = this.add(other)
    .with(CapitalGainParameters.DEFAULT_PARAMETERS.monetaryRound)

operator fun Money.minus(other: Money): Money = this.subtract(other)
    .with(CapitalGainParameters.DEFAULT_PARAMETERS.monetaryRound)

operator fun Money.times(other: Long): Money = this.multiply(other)
    .with(CapitalGainParameters.DEFAULT_PARAMETERS.monetaryRound)

operator fun Money.times(other: BigDecimal): Money = this.multiply(other)
    .with(CapitalGainParameters.DEFAULT_PARAMETERS.monetaryRound)

operator fun Money.div(other: Long): Money = this.divide(other)
    .with(CapitalGainParameters.DEFAULT_PARAMETERS.monetaryRound)

fun Money.max(other: Money): Money = if (this > other) this else other
