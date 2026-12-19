package org.ReBakaSU.ReBakaSU.domain.usecase

import org.ReBakaSU.ReBakaSU.data.application.ApplicationControlRepository

class EnsureManagerInstalledUseCase(
    private val repository: ApplicationControlRepository,
) {
    suspend operator fun invoke(): Result<Unit> = repository.ensureManagerInstalled()
}
