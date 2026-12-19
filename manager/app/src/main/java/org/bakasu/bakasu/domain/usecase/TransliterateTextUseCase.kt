package org.ReBakaSU.ReBakaSU.domain.usecase

import org.ReBakaSU.ReBakaSU.domain.text.TextTransliterator

class TransliterateTextUseCase(private val transliterator: TextTransliterator) {
    operator fun invoke(value: String): String = transliterator.transliterate(value)
}
