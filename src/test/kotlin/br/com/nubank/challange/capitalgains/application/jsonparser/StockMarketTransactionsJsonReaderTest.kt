package br.com.nubank.challange.capitalgains.application.jsonparser

import br.com.nubank.challange.capitalgains.application.jsonparser.deserializer.MoneyDeserializer
import br.com.nubank.challange.capitalgains.application.jsonparser.mapping.StockMarketTransactionMapping
import br.com.nubank.challange.capitalgains.application.jsonparser.serializer.MoneySerializer
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import br.com.nubank.challange.capitalgains.domain.entities.OperationType
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.core.JsonToken
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import io.mockk.every
import io.mockk.mockk
import java.io.InputStream
import java.math.BigDecimal
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.skyscreamer.jsonassert.JSONParser

class StockMarketTransactionsJsonReaderTest {

    private val inputStream = mockk<InputStream>()
    private val objectMapper = mockk<ObjectMapper>()

    @Test
    fun `hasNext should return false when stream ends`() {
        val jsonParser = mockk<JsonParser>()
        every { objectMapper.createParser(inputStream) } returns jsonParser
        every { jsonParser.hasCurrentToken() } returns false
        every { jsonParser.nextToken() } returns null
        every { jsonParser.currentToken } returns null
        val stockMarketTransactionsJsonReader = StockMarketTransactionsJsonReader(inputStream, objectMapper)
        val hasNext = stockMarketTransactionsJsonReader.hasNext()
        assertFalse(hasNext)
    }

    @Test
    fun `hasNext should return true when there is elements in the input`() {
        val value = StockMarketTransactionMapping(
            operationType = OperationType.SELL,
            unitCost = Money.of(BigDecimal("941.32"), CapitalGainParameters.DEFAULT_PARAMETERS.currencyUnit),
            quantity = 95
        )
        val jsonParser = mockk<JsonParser>()
        every { objectMapper.createParser(inputStream) } returns jsonParser
        every { jsonParser.hasCurrentToken() } returns false
        every { jsonParser.nextToken() } returns JsonToken.START_ARRAY
        every { jsonParser.currentToken } returns JsonToken.START_ARRAY andThen JsonToken.START_ARRAY
        every { jsonParser.nextToken() } returns JsonToken.START_OBJECT
        every { jsonParser.readValueAs(StockMarketTransactionMapping::class.java) } returns value
        every { jsonParser.nextToken() } returns JsonToken.START_OBJECT
        every { jsonParser.currentToken } returns JsonToken.START_OBJECT
        val stockMarketTransactionsJsonReader = StockMarketTransactionsJsonReader(inputStream, objectMapper)
        val hasNext = stockMarketTransactionsJsonReader.hasNext()
        assertTrue(hasNext)
    }

    @Test
    fun `next should throw NoSuchElementException no more elements in the stream`() {
        val jsonParser = mockk<JsonParser>()
        every { objectMapper.createParser(inputStream) } returns jsonParser
        every { jsonParser.hasCurrentToken() } returns false
        every { jsonParser.nextToken() } returns null
        every { jsonParser.currentToken } returns null

        val stockMarketTransactionsJsonReader = StockMarketTransactionsJsonReader(inputStream, objectMapper)

        assertThrows<NoSuchElementException> {
            stockMarketTransactionsJsonReader.next()
        }
    }
}
