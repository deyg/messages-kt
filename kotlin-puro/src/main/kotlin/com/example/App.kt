\
package com.example

import java.text.MessageFormat
import java.util.*
import java.io.InputStreamReader
import java.util.PropertyResourceBundle

object Messages {
    private fun bundle(baseName: String, locale: Locale): ResourceBundle {
        val control = object : ResourceBundle.Control() {
            override fun newBundle(
                baseName: String,
                locale: Locale,
                format: String,
                loader: ClassLoader,
                reload: Boolean
            ): ResourceBundle {
                val bundleName = toBundleName(baseName, locale)
                val resourceName = toResourceName(bundleName, "properties")
                val stream = if (reload) {
                    loader.getResource(resourceName)?.openConnection()?.apply { useCaches = false }?.getInputStream()
                } else {
                    loader.getResourceAsStream(resourceName)
                } ?: throw MissingResourceException("Not found", baseName, resourceName)
                stream.use { return PropertyResourceBundle(InputStreamReader(it, Charsets.UTF_8)) }
            }
        }
        return ResourceBundle.getBundle(baseName, locale, control)
    }
    fun get(key: String, locale: Locale, vararg args: Any?): String {
        val rb = bundle("messages", locale)
        val pattern = rb.getString(key)
        return MessageFormat(pattern, locale).format(args)
    }
}

fun main() {
    val en = Locale.US
    val pt = Locale("pt", "BR")
    println(Messages.get("hello", en, "Denn"))
    println(Messages.get("hello", pt, "Denn"))
    println(Messages.get("order.summary", en, 3, "$19.90"))
    println(Messages.get("order.summary", pt, 3, "R$ 19,90"))
}
