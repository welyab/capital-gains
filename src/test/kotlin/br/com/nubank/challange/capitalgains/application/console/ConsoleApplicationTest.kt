package br.com.nubank.challange.capitalgains.application.console

import br.com.nubank.challange.capitalgains.domain.configs.CapitalGainParameters
import com.fasterxml.jackson.core.JsonParseException
import java.io.ByteArrayOutputStream
import java.math.BigDecimal
import java.math.RoundingMode
import javax.money.Monetary
import org.javamoney.moneta.Money
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.skyscreamer.jsonassert.JSONAssert

class ConsoleApplicationTest {

    private val currencyUnitBrl = Monetary.getCurrency("BRL")

    @ParameterizedTest
    @CsvSource(
        textBlock = """
            /testfiles/case-1.input.jsonl, /testfiles/case-1.output.jsonl
            /testfiles/case-2.input.jsonl, /testfiles/case-2.output.jsonl
            /testfiles/case-1-2.input.jsonl, /testfiles/case-1-2.output.jsonl
            /testfiles/case-3.input.jsonl, /testfiles/case-3.output.jsonl
            /testfiles/case-4.input.jsonl, /testfiles/case-4.output.jsonl
            /testfiles/case-5.input.jsonl, /testfiles/case-5.output.jsonl
            /testfiles/case-6.input.jsonl, /testfiles/case-6.output.jsonl
            /testfiles/case-7.input.jsonl, /testfiles/case-7.output.jsonl
            /testfiles/case-8.input.jsonl, /testfiles/case-8.output.jsonl
            /testfiles/case-9.input.jsonl, /testfiles/case-9.output.jsonl
            /testfiles/case-10.input.jsonl, /testfiles/case-10.output.jsonl"""
    )
    fun `Parsing JSON and process operation should work properly`(
        jsonInputFile: String,
        expectedJsonOutputFile: String
    ) {
        val output = ByteArrayOutputStream()
        ConsoleApplication(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS,
            dataInput = javaClass.getResourceAsStream(jsonInputFile),
            dataOutput = output,
        ).start()
        JSONAssert.assertEquals(
            javaClass.getResourceAsStream(expectedJsonOutputFile).readBytes().decodeToString(),
            output.toByteArray().decodeToString(),
            false
        )
    }

    @Test
    fun `Bad formatted json should throw JsonParseException`() {
        val jsonInput = """
            [{"operation":"buy","unit-cost":10.00,
        """.trimIndent()
        val application = ConsoleApplication(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS,
            dataInput = jsonInput.byteInputStream(),
            dataOutput = ByteArrayOutputStream(),
        )

        assertThrows<JsonParseException> {
            application.start()
        }
    }

    @Test
    fun `Bad formatted json should generate output until JsonParseException occurs`() {
        val jsonInput = """
            [{"operation":"buy","unit-cost":10.00,"quantity":100},{"operation":"sell","unit-cost":15.00
        """.trimIndent()
        val output = ByteArrayOutputStream()
        val application = ConsoleApplication(
            capitalGainParameters = CapitalGainParameters.DEFAULT_PARAMETERS,
            dataInput = jsonInput.byteInputStream(),
            dataOutput = output,
        )

        assertThrows<JsonParseException> {
            application.start()
        }
        Assertions.assertEquals(
            """[{"tax":0.00}""",
            output.toByteArray().decodeToString()
        )
    }
}
