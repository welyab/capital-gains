package br.com.nubank.challange.capitalgains.commons.exts

fun Boolean.whenTrue(action: () -> Unit): Boolean {
    if (this) {
        action()
    }
    return this
}
