package br.com.nubank.challange.capitalgains.application.jsonparser.deserializer

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import io.mockk.every
import io.mockk.mockk
import java.math.BigDecimal
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class MoneyDeserializerTest {

    private val moneyDeserializer = MoneyDeserializer()
    private val jsonParser = mockk<JsonParser>()
    private val deserializationContext = mockk<DeserializationContext>()

    @Test
    fun `Deserialize should parse text number no money properly`() {
        val textValue = "951.45"
        every { jsonParser.text } returns textValue
        val createdMoney = moneyDeserializer.deserialize(
            jsonParser,
            deserializationContext
        )
        Assertions.assertEquals(
            Money.of(BigDecimal(textValue), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            createdMoney
        )
    }

    @Test
    fun `Deserialize should throw Exception when bad-formed number appers`() {
        val textValue = "abc"
        every { jsonParser.text } returns textValue
        assertThrows<Exception> {
            moneyDeserializer.deserialize(
                jsonParser,
                deserializationContext
            )
        }
    }
}
