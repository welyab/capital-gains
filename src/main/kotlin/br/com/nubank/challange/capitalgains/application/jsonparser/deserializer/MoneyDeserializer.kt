package br.com.nubank.challange.capitalgains.application.jsonparser.deserializer

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonDeserializer
import java.math.BigDecimal
import org.javamoney.moneta.Money

class MoneyDeserializer : JsonDeserializer<Money>() {

    override fun deserialize(parser: JsonParser, ctxt: DeserializationContext): Money {
        return Money.of(
            BigDecimal(parser.text),
            CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit
        )
    }
}
