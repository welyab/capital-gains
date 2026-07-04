package br.com.nubank.challange.capitalgains.application.jsonparser.dto

enum class Position(
    val isFirst: Boolean,
    val isLast: Boolean
) {
    BOTH(true, true),
    FIRST(true, false),
    MIDDLE(false, false),
    LAST(false, true);

    companion object {
        fun create(
            isFirst: Boolean,
            isLast: Boolean
        ): Position {
            return when {
                isFirst && isLast -> BOTH
                else -> when {
                    isFirst -> FIRST
                    isLast -> LAST
                    else -> MIDDLE
                }
            }
        }
    }
}
