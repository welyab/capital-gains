package br.com.nubank.challange.capitalgains.application.jsonparser.serializer

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.databind.JsonSerializer
import com.fasterxml.jackson.databind.SerializerProvider
import java.math.BigDecimal
import org.javamoney.moneta.Money

class MoneySerializer : JsonSerializer<Money>() {

    override fun serialize(value: Money, gen: JsonGenerator, serializers: SerializerProvider) {
        gen.writeNumber(
            value.number
                .numberValue(BigDecimal::class.java)
                .setScale(
                    CapitalGainParameters.DEFAULT_PARAMETERS.scale,
                    CapitalGainParameters.DEFAULT_PARAMETERS.roundingMode
                )
        )
    }
}
