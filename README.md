# Capital Gains

### A Nubank software engineering test

___

This project is a proposed solution for Nubank Capital Gains software engineering test.

___

## Requirements

This software only needs an available Java runtime (JRE) to run and Java Development Kit (JDK) in order to be
constructed from source code.

* Java version: 17

## Technical decisions

This software uses following platforms and libraries/frameworks (detailed choice decisions follows).

* Java platform (JRE/JDK)
* Kotlin programming language
* Jackson as JSON reader and writer
* Moneta library for money operations associated with some currency
* JUnit for unit tests
* JaCoCo for code coverage test reports 
* Detekt for code measurements
* Gradle for build automation

### Java platform

The [Java platform](https://en.wikipedia.org/wiki/Java_(software_platform)) is well-known software platform widely
used in many corporate high critical applications. It has the Java language, the most common programming language
used to construct software to run inside Java Platform.

For this project, Java platform was chosen mainly due to it meeting project requirements, but also due to the developer's 
familiarity with the platform.

### Kotlin programming language

The [Kotlin language](https://kotlinlang.org/) is a multiplatform programming language that can be compiled to 
run inside the Java platform. The language syntax is considered less verbose than the Java language. The multiplatform 
features were not used in this project, focusing only on integration to run inside the Java platform.

For this project, Kotlin was chosen for its complete integration with the Java platform, meeting project requirements
and having a well-known lower verbosity if compared to older versions of the Java Language.

### Jackson

[Jackson](https://github.com/FasterXML/jackson) is a Java library used parse JSON in Java applications. It is one of
the most used libraries in Java ecosystem and also is the default JSON library of Spring Boot framework.

For this project, Jackson was chosen by its stream API, where JSON objects can be constructed from a source without
necessity of complete read to construct Kotlin objects (Java objects). This feature fits to project requirements
where stock market transaction provided in JSON are analyzed as they are reading from source. Also, each incoming
stock market transaction, when processed, has its results delivered to a output in JSON format and here Jackson
stream API is used as well.

### Moneta

[Moneta](https://github.com/JavaMoney/jsr354-ri) is the reference implementation of JSR 354 (Money and Currency API) 
for Java.

For this project, a library to deal with monetary values was chosen because these values are associated with some
currency. So, a library as this decrease chances of mistakes in arithmetic operations with values in different 
currencies, like direct addition of a value in dollar currency into a value expressed in brazilian real.

The project does not deal with different currencies, but as good practice, money type is used to implement business
logic without any increase in project general complexity.

### JUnit, JaCoco and Detekt

[JUnit](https://junit.org/junit5/) is the most used test framework for Java applications. Other alternatives exists,
but choose JUnit is not difficult because it has extensions mechanisms, if necessary, and all major libraries and
frameworks are also testes with JUnit.

[JaCoCo](https://www.jacoco.org/) is a well know test code coverage for Java applications with good support for
Kotlin language running inside JVM. To this project, it fits to show parts of code where unit tests should be applied.
A sample image report of JaCoCo executed in this project follows:

![JaCoCo test report](./assets/jacoco-code-coverage-report.png)

[Detekt](https://github.com/detekt/detekt) is static code analyzer made for Kotlin. For this project, it fits
to measure overall code complexity with reports. A sample image report of Detekt applied to this project follows:

![Detekt analysis report](./assets/detekt-code-report.png)

### Gradle

[Gradle](https://gradle.org/) is a build tool with support widely support to Java projects and one of the most used
tools, along Maven.

For this project, there is no specific or technical reason other than the developer's familiarity and the ease of creating the project in IntelliJ IDE. Other tools, like Maven, are also viable options.

## Architecture

The program is constructed to work on terminal, reading JSON from standard input and writing JSON to standard output.
The diagram shows a general structured of program:

![software architecture of wishlist](./assets/capital-gains-general-structure.jpg)

A simple way of working can be explained in the following pseudocode:

```
val jsonReader(stdin)
val jsonWriter(stdout)
val capitalGainCalculator()

while(jsonReader.hasNextElement()) {
    val transaction = jsonReader.readSingleStockMarketTransaction()
    val tax = capitalGainCalculator.updateWith(transaction)
    if(transaction.isFirst()) {
        jsonWriter.startArray()
    }
    jsonWriter.write(tax)
    if(transaction.isLast()) {
        jsonWriter.endArray()
        jsonWriter.newLine()
        capitalGainCalculator.clear()
    }
}
```

### JSON format - input and output

The input is provided as JSON. It is expected that each list from input to be a well-formed JSON array where each
element of array is stock market transaction of sell or buy.

Sample input:

```json
[{"operation":"buy","unit-cost":10.00,"quantity":100},{"operation":"sell","unit-cost":15.00,"quantity":50},{"operation":"sell","unit-cost":15.00,"quantity":50}]
```

The output is also an array of taxes.

Sample output:

```json
[{"tax":0.00},{"tax":0.00},{"tax":0.00}]
```

In addition, these input and output looks like [JSON Lines](https://jsonlines.org/) format, although the provided test
does not mention it. JSON Lines, basically, is a file where each list has a well-formed json object, like array, object
or even a single json value like string, number, null, true, false...

## Build, run, test

This software uses Gradle for automation of some aspects of build.

### Build the project

```shell
$ ./gradlew clean build
```

### Running in project unit tests

### Build with Docker

## IDE

This software was built using IntelliJ IDE Community Edition.

As Gradle based project, it is expected that project also works in Eclipse IDE with Gradle support. But any text editor
can be used as VS Code, Notepad++, Sublime Text or Vim. Gradle commands can be used with its powerful CLI interface.

> ⚠️ **Pay attention**
>
> Before try to use Vim text editor without previous knowledge, read this article
> explaining how to exit VIM: https://saturncloud.io/blog/how-do-i-exit-the-vim-editor/
