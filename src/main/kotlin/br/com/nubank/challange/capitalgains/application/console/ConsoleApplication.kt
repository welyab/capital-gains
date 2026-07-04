package br.com.nubank.challange.capitalgains.application.console

import br.com.nubank.challange.capitalgains.application.jsonparser.StockMarketTransactionsJsonReader
import br.com.nubank.challange.capitalgains.application.jsonparser.TaxJsonWriter
import br.com.nubank.challange.capitalgains.domain.services.components.capitalgaincalculator.CapitalGainCalculator
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.KotlinModule
import java.io.Closeable
import java.io.InputStream
import java.io.OutputStream

class ConsoleApplication(
    private val capitalGainParameters: CapitalGainParameters,
    dataInput: InputStream,
    dataOutput: OutputStream,
) : Closeable {

    private val jsonObjectMapper = ObjectMapper().apply {
        registerModule(
            KotlinModule.Builder().build()
        )
    }

    private val stockMarketTransactionIterator = StockMarketTransactionsJsonReader(
        inputStream = dataInput,
        objectMapper = jsonObjectMapper
    )

    private val jsonWriter = TaxJsonWriter(
        outputStream = dataOutput,
        objectMapper = jsonObjectMapper
    )

    fun start() {
        val capitalGainCalculator = CapitalGainCalculator(
            capitalGainParameters = capitalGainParameters
        )
        while (stockMarketTransactionIterator.hasNext()) {
            val stockMarketTransactionItem = stockMarketTransactionIterator.next()
            val tax = capitalGainCalculator.updateWithTransaction(
                stockMarketTransaction = stockMarketTransactionItem.stockMarketTransaction
            )

            jsonWriter.write(
                tax = tax,
                position = stockMarketTransactionItem.position
            )

            if (stockMarketTransactionItem.position.isLast) {
                capitalGainCalculator.clear()
            }
        }
    }

    override fun close() {
        kotlin.runCatching { stockMarketTransactionIterator.close() }
        kotlin.runCatching { jsonWriter.close() }
    }
}

