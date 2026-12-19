package org.ReBakaSU.ReBakaSU.domain.text

fun interface TextTransliterator {
    fun transliterate(value: String): String
}
