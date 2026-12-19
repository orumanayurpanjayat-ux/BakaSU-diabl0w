package org.ReBakaSU.ReBakaSU.domain.usecase

import java.io.File
import org.ReBakaSU.ReBakaSU.data.logging.BugreportRepository

class GenerateBugreportUseCase(
    private val repository: BugreportRepository,
) {
    operator fun invoke(): File = repository.create()
}
