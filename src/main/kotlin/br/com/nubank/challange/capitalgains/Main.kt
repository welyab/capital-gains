@file:JvmName("Main")

package br.com.nubank.challange.capitalgains

import br.com.nubank.challange.capitalgains.application.console.ConsoleApplication
import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import kotlin.concurrent.thread

fun main() {
    val app = ConsoleApplication(
        capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS,
        dataInput = System.`in`,
        dataOutput = System.out
    )
    val shutdownHook = thread(start = false) {
        app.close()
    }
    Runtime.getRuntime().addShutdownHook(shutdownHook)
    try {
        app.start()
    } finally {
        runCatching { Runtime.getRuntime().removeShutdownHook(shutdownHook) }
        app.close()
    }
}
