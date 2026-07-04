package br.com.nubank.challange.capitalgains.application.jsonparser

import br.com.nubank.challange.capitalgains.application.jsonparser.dto.Position
import br.com.nubank.challange.capitalgains.application.jsonparser.mapping.toTaxMapping
import br.com.nubank.challange.capitalgains.domain.entities.Tax
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter
import com.fasterxml.jackson.databind.ObjectMapper
import java.io.Closeable
import java.io.OutputStream

class TaxJsonWriter(
    private val outputStream: OutputStream,
    val objectMapper: ObjectMapper
) : Closeable {

    private val jsonGenerator = objectMapper.createGenerator(outputStream).apply {
        prettyPrinter = MinimalPrettyPrinter("")
    }

    fun write(
        tax: Tax,
        position: Position
    ) {
        if (position.isFirst) {
            jsonGenerator.writeStartArray()
        }
        jsonGenerator.writeObject(tax.toTaxMapping())
        if (position.isLast) {
            jsonGenerator.writeEndArray()
            jsonGenerator.writeRaw(System.lineSeparator())
        }
        jsonGenerator.flush()
        outputStream.flush()
    }

    override fun close() {
        kotlin.runCatching { outputStream.close() }
        kotlin.runCatching { jsonGenerator.close() }
    }
}
