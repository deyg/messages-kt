\
package com.example

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.MessageSource
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RestController
import java.util.*

@SpringBootApplication
class DemoApplication

fun main(args: Array<String>) {
    runApplication<DemoApplication>(*args)
}

@RestController
class GreetingController(private val messageSource: MessageSource) {

    @GetMapping("/hello")
    fun hello(@RequestHeader(name = "Accept-Language", required = false) lang: String?): Map<String, String> {
        val locale = lang?.let { Locale.forLanguageTag(it) } ?: Locale.US
        val msg = messageSource.getMessage("greet", arrayOf("Denn"), locale)
        return mapOf("message" to msg, "locale" to locale.toLanguageTag())
    }
}
