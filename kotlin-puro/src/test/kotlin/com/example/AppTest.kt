\
package com.example

import org.junit.jupiter.api.Test
import java.util.*
import kotlin.test.assertEquals

class AppTest {
    @Test
    fun `pt-BR hello`() {
        val msg = Messages.get("hello", Locale("pt", "BR"), "Denn")
        assertEquals("Olá, Denn!", msg)
    }
}
