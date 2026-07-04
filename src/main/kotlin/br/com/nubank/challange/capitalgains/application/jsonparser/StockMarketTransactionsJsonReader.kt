package br.com.nubank.challange.capitalgains.application.jsonparser

import br.com.nubank.challange.capitalgains.application.jsonparser.dto.Position
import br.com.nubank.challange.capitalgains.application.jsonparser.dto.Position.FIRST
import br.com.nubank.challange.capitalgains.application.jsonparser.dto.Position.LAST
import br.com.nubank.challange.capitalgains.application.jsonparser.dto.Position.MIDDLE
import br.com.nubank.challange.capitalgains.application.jsonparser.dto.StockMarketTransactionItem
import br.com.nubank.challange.capitalgains.application.jsonparser.mapping.StockMarketTransactionMapping
import br.com.nubank.challange.capitalgains.commons.exts.whenTrue
import com.fasterxml.jackson.core.JsonToken.END_ARRAY
import com.fasterxml.jackson.core.JsonToken.START_ARRAY
import com.fasterxml.jackson.databind.ObjectMapper
import java.io.Closeable
import java.io.InputStream

class StockMarketTransactionsJsonReader(
    private val inputStream: InputStream,
    objectMapper: ObjectMapper
) : Iterator<StockMarketTransactionItem>,
    Closeable {

    private val jsonParser = objectMapper.createParser(inputStream)
    private var buffer: StockMarketTransactionItem? = null

    override fun hasNext(): Boolean {
        if (buffer != null) {
            return true
        }
        buffer = tryReadNextStockMarketTransactionItem()
        return buffer != null
    }

    override fun next(): StockMarketTransactionItem {
        if (!hasNext()) {
            throw NoSuchElementException("No more stock market transactions in the stream")
        }
        val value = buffer!!
        buffer = null
        return value
    }

    private fun tryReadNextStockMarketTransactionItem(): StockMarketTransactionItem? {
        if (!jsonParser.hasCurrentToken()) {
            jsonParser.nextToken()
        }
        if (jsonParser.currentToken == END_ARRAY) {
            jsonParser.nextToken()
        }
        var result: StockMarketTransactionItem? = null
        val token = jsonParser.currentToken
        if (token != null) {
            val isArrayStart = (token == START_ARRAY).whenTrue {
                jsonParser.nextToken()
            }
            if (jsonParser.currentToken != null) {
                val stockMarketTransaction = jsonParser.readValueAs(StockMarketTransactionMapping::class.java)
                val isArrayEnd = (jsonParser.nextToken() != null && jsonParser.currentToken == END_ARRAY)
                result = StockMarketTransactionItem(
                    stockMarketTransaction = stockMarketTransaction.toStockMarketTransaction(),
                    position = Position.create(
                        isFirst = isArrayStart,
                        isLast = isArrayEnd
                    )
                )
            }
        }
        return result
    }

    override fun close() {
        kotlin.runCatching { inputStream.close() }
        kotlin.runCatching { jsonParser.close() }
    }
}
