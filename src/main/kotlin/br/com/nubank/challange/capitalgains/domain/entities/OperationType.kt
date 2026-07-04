package br.com.nubank.challange.capitalgains.domain.entities

enum class OperationType(val businessName: String) {
    BUY("buy"),
    SELL("sell");

    companion object {
        private val VALUES = values()

        fun fromBusinessName(businessName: String) : OperationType {
            return VALUES
                .firstOrNull { it.businessName == businessName }
                ?: throw IllegalArgumentException("Unexpected business type: $businessName")
        }
    }
}
