package br.com.nubank.challange.capitalgains.application.jsonparser.serializer

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.databind.SerializerProvider
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.slot
import java.math.BigDecimal
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class MoneySerializerTest {

    private val moneySerializer = MoneySerializer()
    private val jsonGenerator = mockk<JsonGenerator>()
    private val serializerProvider = mockk<SerializerProvider>()

    @Test
    fun `Serialize should serialize money no equivalent BigDecimal`() {
        val value = BigDecimal("12.95")
        val money = Money.of(value, CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit)
        val generatedValueSlot = slot<BigDecimal>()
        every { jsonGenerator.writeNumber(capture(generatedValueSlot)) } just runs
        moneySerializer.serialize(money, jsonGenerator, serializerProvider)
        Assertions.assertEquals(
            value,
            generatedValueSlot.captured
        )
    }
}
