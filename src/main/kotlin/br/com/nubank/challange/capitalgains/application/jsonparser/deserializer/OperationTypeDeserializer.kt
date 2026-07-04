package br.com.nubank.challange.capitalgains.application.jsonparser.deserializer

import br.com.nubank.challange.capitalgains.domain.entities.OperationType
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonDeserializer

class OperationTypeDeserializer : JsonDeserializer<OperationType>() {

    override fun deserialize(parser: JsonParser, ctxt: DeserializationContext?): OperationType {
        return OperationType.fromBusinessName(parser.text)
    }
}
