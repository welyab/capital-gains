package br.com.nubank.challange.capitalgains.application.jsonparser.mapping

import br.com.nubank.challange.capitalgains.application.jsonparser.deserializer.MoneyDeserializer
import br.com.nubank.challange.capitalgains.application.jsonparser.serializer.MoneySerializer
import br.com.nubank.challange.capitalgains.application.jsonparser.deserializer.OperationTypeDeserializer
import br.com.nubank.challange.capitalgains.domain.entities.OperationType
import br.com.nubank.challange.capitalgains.domain.entities.StockMarketTransaction
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import org.javamoney.moneta.Money

data class StockMarketTransactionMapping(
    @JsonProperty("operation")
    @JsonDeserialize(using = OperationTypeDeserializer::class)
    val operationType: OperationType,
    @JsonProperty("unit-cost")
    @JsonDeserialize(using = MoneyDeserializer::class)
    @JsonSerialize(using = MoneySerializer::class)
    val unitCost: Money,
    @JsonProperty("quantity")
    val quantity: Long
) {
    fun toStockMarketTransaction() = StockMarketTransaction(
        operationType = operationType,
        unitCost = unitCost,
        quantity = quantity
    )
}
