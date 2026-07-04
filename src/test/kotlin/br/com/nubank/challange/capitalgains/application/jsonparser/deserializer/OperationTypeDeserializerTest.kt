package br.com.nubank.challange.capitalgains.application.jsonparser.deserializer

import br.com.nubank.challange.capitalgains.domain.entities.OperationType
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import io.mockk.every
import io.mockk.mockk
import kotlin.test.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class OperationTypeDeserializerTest {

    private val operationTypeDeserializer = OperationTypeDeserializer()
    private val jsonParser = mockk<JsonParser>()
    private val deserializationContext = mockk<DeserializationContext>()

    @Test
    fun `Deserialize should parse OperationType business names properly`() {
        OperationType.values().forEach { operationType ->
            every { jsonParser.text } returns operationType.businessName
            val createdOperationType = operationTypeDeserializer.deserialize(jsonParser, deserializationContext)
            assertEquals(
                operationType,
                createdOperationType
            )
        }
    }

    @Test
    fun `Deserialize should throw Exception business type is unknown`() {
        every { jsonParser.text } returns "##unknow-operation##"
        assertThrows<Exception> {
            operationTypeDeserializer.deserialize(
                jsonParser,
                deserializationContext
            )
        }
    }
}
