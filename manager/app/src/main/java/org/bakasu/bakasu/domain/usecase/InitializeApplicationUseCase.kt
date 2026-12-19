package org.ReBakaSU.ReBakaSU.domain.usecase

import org.ReBakaSU.ReBakaSU.data.AppSettingsRepository
import org.ReBakaSU.ReBakaSU.data.startup.ApplicationInitializationRepository
import org.ReBakaSU.ReBakaSU.data.startup.StartupRepository

class InitializeApplicationUseCase(
    private val settingsRepository: AppSettingsRepository,
    private val startupRepository: StartupRepository,
    private val initializationRepository: ApplicationInitializationRepository,
) {
    suspend operator fun invoke() {
        runCatching {
            settingsRepository.preload()
            initializationRepository.initialize()
        }.onSuccess {
            startupRepository.markReady()
        }.onFailure { error ->
            startupRepository.markFailed(error)
        }
    }
}
