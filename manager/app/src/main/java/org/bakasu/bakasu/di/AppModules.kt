package org.ReBakaSU.ReBakaSU.di

import coil.ImageLoader
import java.io.File
import java.util.Locale
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import me.zhanghai.android.appiconloader.coil.AppIconFetcher
import me.zhanghai.android.appiconloader.coil.AppIconKeyer
import okhttp3.Cache
import okhttp3.OkHttpClient
import org.ReBakaSU.ReBakaSU.BuildConfig
import org.ReBakaSU.ReBakaSU.data.AppSettingsRepository
import org.ReBakaSU.ReBakaSU.data.application.ApplicationControlRepository
import org.ReBakaSU.ReBakaSU.data.application.DynamicManagerRepository
import org.ReBakaSU.ReBakaSU.data.count.CountRepository
import org.ReBakaSU.ReBakaSU.data.download.DownloadRepository
import org.ReBakaSU.ReBakaSU.data.file.ModuleFileRepository
import org.ReBakaSU.ReBakaSU.data.flash.FlashRepository
import org.ReBakaSU.ReBakaSU.data.kernel.KernelRepository
import org.ReBakaSU.ReBakaSU.data.kernel.UmountRepository
import org.ReBakaSU.ReBakaSU.data.logging.BugreportRepository
import org.ReBakaSU.ReBakaSU.data.logging.SulogRepository
import org.ReBakaSU.ReBakaSU.data.module.ModuleActionRepository
import org.ReBakaSU.ReBakaSU.data.module.ModuleCatalogRepository
import org.ReBakaSU.ReBakaSU.data.module.ModuleIconRepository
import org.ReBakaSU.ReBakaSU.data.module.ModulePreferencesRepository
import org.ReBakaSU.ReBakaSU.data.module.ModuleReleaseRepository
import org.ReBakaSU.ReBakaSU.data.module.ModuleRepository
import org.ReBakaSU.ReBakaSU.data.module.RepositorySourceStore
import org.ReBakaSU.ReBakaSU.data.module.registry.KernelSuRegistryRepository
import org.ReBakaSU.ReBakaSU.data.network.NetworkRequestRepository
import org.ReBakaSU.ReBakaSU.data.network.NetworkStatusRepository
import org.ReBakaSU.ReBakaSU.data.network.WebResourceRepository
import org.ReBakaSU.ReBakaSU.data.packageinfo.AppIconDataSource
import org.ReBakaSU.ReBakaSU.data.packageinfo.InstalledPackageCache
import org.ReBakaSU.ReBakaSU.data.packageinfo.InstalledPackageRepository
import org.ReBakaSU.ReBakaSU.data.packageinfo.RootServiceRepository
import org.ReBakaSU.ReBakaSU.data.packageinfo.SuperUserRepository
import org.ReBakaSU.ReBakaSU.data.profile.ProfileRepository
import org.ReBakaSU.ReBakaSU.data.profile.ProfileTemplateRepository
import org.ReBakaSU.ReBakaSU.data.script.ScriptRepository
import org.ReBakaSU.ReBakaSU.data.settings.LocaleHelper
import org.ReBakaSU.ReBakaSU.data.settings.LocaleRepository
import org.ReBakaSU.ReBakaSU.data.settings.SettingsPlatformRepository
import org.ReBakaSU.ReBakaSU.data.shell.KsuCliRepository
import org.ReBakaSU.ReBakaSU.data.shell.ShortcutRepository
import org.ReBakaSU.ReBakaSU.data.startup.ApplicationInitializationRepository
import org.ReBakaSU.ReBakaSU.data.startup.StartupRepository
import org.ReBakaSU.ReBakaSU.data.susfs.SuSFSConfigHelper
import org.ReBakaSU.ReBakaSU.data.susfs.SuSFSRepository
import org.ReBakaSU.ReBakaSU.data.system.HomeRuntimeRepository
import org.ReBakaSU.ReBakaSU.data.system.HomeStateRepository
import org.ReBakaSU.ReBakaSU.data.text.HanziToPinyin
import org.ReBakaSU.ReBakaSU.data.theme.MonetCompatColorSource
import org.ReBakaSU.ReBakaSU.data.theme.ThemeRepository
import org.ReBakaSU.ReBakaSU.data.update.ManagerUpdateRepository
import org.ReBakaSU.ReBakaSU.data.webui.WebUiRepository
import org.ReBakaSU.ReBakaSU.domain.text.TextTransliterator
import org.ReBakaSU.ReBakaSU.domain.usecase.AddModuleRepositoryUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.AddUmountPathUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ApplyLanguageUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.BackupAllowlistUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.CalculateInstalledModuleSizeUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.CheckFlashModuleMountUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.CheckManagerUpdateUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.CleanSulogUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ClearDynamicManagerUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ConfigureSuLogUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ControlAppUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.DeleteProfileTemplateUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.EnableSulogUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.EnqueueDownloadUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.EnqueueManagerUpdateUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.EnsureManagerInstalledUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ExecuteFlashOperationUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ExecuteModuleActionUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ExportProfileTemplatesUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ExtractModuleIdUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ExtractModuleNameUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.FetchRemoteTextUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GenerateBugreportUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetAppProfileUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetAppSepolicyUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetBooleanPreferenceUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetCatalogModuleUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetDefaultUmountModulesUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetHomeBasicInfoUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetInstallEnvironmentUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetKernelFeatureSettingsUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetKernelStatusUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetLastScriptRunUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetManagerRuntimeInfoUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetModuleReadmeUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetModuleReleaseDetailsUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetModuleUpdateChangelogUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetPlatformFeatureStatusUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetProfileTemplateUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetStringPreferenceUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetStringSetPreferenceUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetSuSFSStatusUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.GetSuperUserAppGroupUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ImportAllowlistUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ImportProfileTemplatesUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.InitializeApplicationUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.IsCatalogModuleCurrentUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.IsLateLoadModeUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.IsModuleUriAccessibleUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.IsNetworkAvailableUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.IsSoftRebootPreferredUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.IsSystemLanguageSettingsUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.LaunchSystemLanguageSettingsUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.LoadModuleIconUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.LoadSettingsPlatformUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveAssetDownloadUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveCatalogModulesUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveDownloadUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveDynamicManagerStateUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveInstalledModulesUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveKernelFlashUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveModuleCatalogRefreshingUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveProfileTemplateOfflineUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveProfileTemplateRefreshingUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveProfileTemplatesUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveRepositorySourcesUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveStartupStateUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveSulogStateUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveSuperUserStateUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ObserveUmountStateUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.PeekOneshotScriptUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.PrepareScriptUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RebootUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RefreshDynamicManagerUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RefreshInstalledModulesUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RefreshModuleCatalogUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RefreshProfileTemplatesUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RefreshSulogUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RefreshSuperUsersUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RefreshUmountPathsUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ReleaseScriptUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RemoveModuleRepositoryUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RemovePreferenceUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RemoveUmountPathUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RenameModuleRepositoryUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ResolveModuleUpdateUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.RunScriptUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SaveModuleActionLogUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SaveProfileTemplateUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SelectDynamicManagerUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetAppProfileUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetAppSepolicyUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetBooleanPreferenceUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetDefaultUmountModulesUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetKernelUmountEnabledUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetManualDynamicManagerUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetModuleEnabledUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetModuleRemovedUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetSelinuxHideEnabledUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetShellSuAdbOnlyEnabledUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetStringPreferenceUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetStringSetPreferenceUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SetSuEnabledUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.StartKernelFlashUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.SuSFSConfigUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.TakeModuleUriPermissionUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.TransliterateTextUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.UpdateAppearanceUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.UpdateCachedModuleEnabledUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.UpdatePlatformSettingUseCase
import org.ReBakaSU.ReBakaSU.domain.usecase.ValidateSepolicyUseCase
import org.ReBakaSU.ReBakaSU.ui.activity.util.ThemeUtils
import org.ReBakaSU.ReBakaSU.ui.component.ZipFileDetector
import org.ReBakaSU.ReBakaSU.ui.theme.BackgroundManager
import org.ReBakaSU.ReBakaSU.ui.theme.CardConfig
import org.ReBakaSU.ReBakaSU.ui.theme.ThemeConfig
import org.ReBakaSU.ReBakaSU.ui.util.Shortcut
import org.ReBakaSU.ReBakaSU.ui.viewmodel.AppProfileViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.DynamicManagerViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.ExecuteModuleActionViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.FlashViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.HomeViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.InstallViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.KernelFlashViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.MainIntentViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.ModuleDetailViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.ModuleRepoViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.ModuleViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.RepositorySourcesViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.ScriptRunViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.SettingsViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.SuSFSViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.SulogViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.SuperUserViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.TemplateEditorViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.TemplateViewModel
import org.ReBakaSU.ReBakaSU.ui.viewmodel.UmountManagerScreenViewModel
import org.ReBakaSU.ReBakaSU.ui.webui.MonetColorsProvider
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.core.qualifier.named
import org.koin.dsl.bind
import org.koin.dsl.module

val applicationScopeQualifier = named("applicationScope")

val coreModule = module {
    single<CoroutineScope>(applicationScopeQualifier) {
        CoroutineScope(SupervisorJob() + Dispatchers.IO)
    }
    single {
        OkHttpClient.Builder()
            .cache(Cache(File(androidApplication().cacheDir, "okhttp"), 10L * 1024L * 1024L))
            .addInterceptor { chain ->
                chain.proceed(
                    chain.request().newBuilder()
                        .header("User-Agent", "ReBakaSU/${BuildConfig.VERSION_CODE}")
                        .header("Accept-Language", Locale.getDefault().toLanguageTag())
                        .build(),
                )
            }
            .connectTimeout(5, TimeUnit.SECONDS)
            .readTimeout(5, TimeUnit.SECONDS)
            .writeTimeout(5, TimeUnit.SECONDS)
            .build()
    }
    single {
        val application = androidApplication()
        val iconSize = application.resources.getDimensionPixelSize(android.R.dimen.app_icon_size)
        ImageLoader.Builder(application)
            .components {
                add(AppIconKeyer())
                add(AppIconFetcher.Factory(iconSize, false, application))
            }
            .build()
    }
}

val repositoryModule = module {
    single { KsuCliRepository(androidApplication()) }
    singleOf(::CountRepository)
    singleOf(::InstalledPackageCache)
    singleOf(::AppIconDataSource)
    singleOf(::RootServiceRepository)
    singleOf(::InstalledPackageRepository)
    single {
        SuperUserRepository(
            application = get(),
            cache = get(),
            installedPackageRepository = get(),
            profileRepository = get(),
            applicationScope = get(applicationScopeQualifier),
        )
    }
    single {
        AppSettingsRepository(
            context = androidApplication(),
            applicationScope = get(applicationScopeQualifier),
        )
    }
    singleOf(::StartupRepository)
    single {
        ApplicationInitializationRepository(
            application = get(),
            imageLoader = get(),
            applicationScope = get(applicationScopeQualifier),
            flashRepository = get(),
            ksuCliRepository = get(),
        )
    }
    singleOf(::ManagerUpdateRepository)
    singleOf(::ApplicationControlRepository)
    singleOf(::DownloadRepository)
    single { FlashRepository(get(), get(applicationScopeQualifier), get(), get()) }
    singleOf(::KernelRepository)
    singleOf(::HomeRuntimeRepository)
    singleOf(::HomeStateRepository)
    singleOf(::NetworkStatusRepository)
    singleOf(::NetworkRequestRepository)
    singleOf(::DynamicManagerRepository)
    singleOf(::SulogRepository)
    singleOf(::BugreportRepository)
    singleOf(::UmountRepository)
    singleOf(::ModuleCatalogRepository)
    single { ModuleReleaseRepository(get(), get(applicationScopeQualifier)) }
    singleOf(::ModuleIconRepository)
    single { KernelSuRegistryRepository(get(), get(), get(), get()) }
    singleOf(::RepositorySourceStore)
    singleOf(::ModuleRepository)
    singleOf(::ModulePreferencesRepository)
    singleOf(::ModuleActionRepository)
    single { ScriptRepository(androidApplication(), get(), get(applicationScopeQualifier)) }
    singleOf(::WebResourceRepository)
    singleOf(::WebUiRepository)
    singleOf(::ModuleFileRepository)
    singleOf(::ProfileRepository)
    singleOf(::ProfileTemplateRepository)
    singleOf(::SuSFSConfigHelper)
    singleOf(::SuSFSRepository)
    singleOf(::MonetCompatColorSource)
    singleOf(::ThemeRepository)
    single {
        val themeRepository = get<ThemeRepository>()
        ThemeConfig(themeRepository::defaultSeedColor)
    }
    singleOf(::CardConfig)
    singleOf(::BackgroundManager)
    singleOf(::ThemeUtils)
    singleOf(::LocaleHelper)
    singleOf(::LocaleRepository)
    singleOf(::SettingsPlatformRepository)
    singleOf(::ShortcutRepository)
    singleOf(::Shortcut)
    singleOf(::MonetColorsProvider)
    singleOf(::ZipFileDetector)
    single { HanziToPinyin.create() } bind TextTransliterator::class
}

val useCaseModule = module {
    factoryOf(::InitializeApplicationUseCase)
    factoryOf(::GetHomeBasicInfoUseCase)
    factoryOf(::IsNetworkAvailableUseCase)
    factoryOf(::LoadSettingsPlatformUseCase)
    factoryOf(::UpdateAppearanceUseCase)
    factoryOf(::UpdatePlatformSettingUseCase)
    factoryOf(::GetPlatformFeatureStatusUseCase)
    factoryOf(::IsSoftRebootPreferredUseCase)
    factoryOf(::CheckManagerUpdateUseCase)
    factoryOf(::EnsureManagerInstalledUseCase)
    factoryOf(::RebootUseCase)
    factoryOf(::EnqueueDownloadUseCase)
    factoryOf(::EnqueueManagerUpdateUseCase)
    factoryOf(::ObserveDownloadUseCase)
    factoryOf(::ObserveAssetDownloadUseCase)
    factoryOf(::GetKernelStatusUseCase)
    factoryOf(::GetInstallEnvironmentUseCase)
    factoryOf(::ExecuteFlashOperationUseCase)
    factoryOf(::CheckFlashModuleMountUseCase)
    factoryOf(::GetManagerRuntimeInfoUseCase)
    factoryOf(::GetKernelFeatureSettingsUseCase)
    factoryOf(::SetSuEnabledUseCase)
    factoryOf(::SetKernelUmountEnabledUseCase)
    factoryOf(::SetShellSuAdbOnlyEnabledUseCase)
    factoryOf(::ConfigureSuLogUseCase)
    factoryOf(::SetSelinuxHideEnabledUseCase)
    factoryOf(::SetDefaultUmountModulesUseCase)
    factoryOf(::IsLateLoadModeUseCase)
    factoryOf(::GetAppProfileUseCase)
    factoryOf(::SetAppProfileUseCase)
    factoryOf(::GetAppSepolicyUseCase)
    factoryOf(::SetAppSepolicyUseCase)
    factoryOf(::ControlAppUseCase)
    factoryOf(::ValidateSepolicyUseCase)
    factoryOf(::GetDefaultUmountModulesUseCase)
    factoryOf(::GetSuSFSStatusUseCase)
    factoryOf(::SuSFSConfigUseCase)
    factoryOf(::ApplyLanguageUseCase)
    factoryOf(::IsSystemLanguageSettingsUseCase)
    factoryOf(::LaunchSystemLanguageSettingsUseCase)
    factoryOf(::GenerateBugreportUseCase)
    factoryOf(::ObserveStartupStateUseCase)
    factoryOf(::GetSuperUserAppGroupUseCase)
    factoryOf(::ObserveCatalogModulesUseCase)
    factoryOf(::ObserveModuleCatalogRefreshingUseCase)
    factoryOf(::RefreshModuleCatalogUseCase)
    factoryOf(::GetCatalogModuleUseCase)
    factoryOf(::IsCatalogModuleCurrentUseCase)
    factoryOf(::GetModuleReadmeUseCase)
    factoryOf(::GetModuleReleaseDetailsUseCase)
    factoryOf(::LoadModuleIconUseCase)
    factoryOf(::ResolveModuleUpdateUseCase)
    factoryOf(::GetModuleUpdateChangelogUseCase)
    factoryOf(::ObserveRepositorySourcesUseCase)
    factoryOf(::AddModuleRepositoryUseCase)
    factoryOf(::RenameModuleRepositoryUseCase)
    factoryOf(::RemoveModuleRepositoryUseCase)
    factoryOf(::ObserveProfileTemplatesUseCase)
    factoryOf(::ObserveProfileTemplateRefreshingUseCase)
    factoryOf(::ObserveProfileTemplateOfflineUseCase)
    factoryOf(::RefreshProfileTemplatesUseCase)
    factoryOf(::GetProfileTemplateUseCase)
    factoryOf(::SaveProfileTemplateUseCase)
    factoryOf(::DeleteProfileTemplateUseCase)
    factoryOf(::ImportProfileTemplatesUseCase)
    factoryOf(::ExportProfileTemplatesUseCase)
    factoryOf(::GetBooleanPreferenceUseCase)
    factoryOf(::SetBooleanPreferenceUseCase)
    factoryOf(::GetStringPreferenceUseCase)
    factoryOf(::SetStringPreferenceUseCase)
    factoryOf(::GetStringSetPreferenceUseCase)
    factoryOf(::SetStringSetPreferenceUseCase)
    factoryOf(::ObserveDynamicManagerStateUseCase)
    factoryOf(::RefreshDynamicManagerUseCase)
    factoryOf(::SelectDynamicManagerUseCase)
    factoryOf(::SetManualDynamicManagerUseCase)
    factoryOf(::ClearDynamicManagerUseCase)
    factoryOf(::ObserveSulogStateUseCase)
    factoryOf(::RefreshSulogUseCase)
    factoryOf(::EnableSulogUseCase)
    factoryOf(::CleanSulogUseCase)
    factoryOf(::ObserveUmountStateUseCase)
    factoryOf(::RefreshUmountPathsUseCase)
    factoryOf(::AddUmountPathUseCase)
    factoryOf(::RemoveUmountPathUseCase)
    factoryOf(::ObserveKernelFlashUseCase)
    factoryOf(::StartKernelFlashUseCase)
    factoryOf(::RemovePreferenceUseCase)
    factoryOf(::ObserveSuperUserStateUseCase)
    factoryOf(::RefreshSuperUsersUseCase)
    factoryOf(::BackupAllowlistUseCase)
    factoryOf(::ImportAllowlistUseCase)
    factoryOf(::FetchRemoteTextUseCase)
    factoryOf(::IsModuleUriAccessibleUseCase)
    factoryOf(::TakeModuleUriPermissionUseCase)
    factoryOf(::ExtractModuleNameUseCase)
    factoryOf(::ExtractModuleIdUseCase)
    factoryOf(::ObserveInstalledModulesUseCase)
    factoryOf(::RefreshInstalledModulesUseCase)
    factoryOf(::CalculateInstalledModuleSizeUseCase)
    factoryOf(::UpdateCachedModuleEnabledUseCase)
    factoryOf(::ExecuteModuleActionUseCase)
    factoryOf(::PeekOneshotScriptUseCase)
    factoryOf(::PrepareScriptUseCase)
    factoryOf(::ReleaseScriptUseCase)
    factoryOf(::RunScriptUseCase)
    factoryOf(::GetLastScriptRunUseCase)
    factoryOf(::SaveModuleActionLogUseCase)
    factoryOf(::SetModuleEnabledUseCase)
    factoryOf(::SetModuleRemovedUseCase)
    factoryOf(::TransliterateTextUseCase)
}

val viewModelModule = module {
    viewModel { parameters -> ScriptRunViewModel(parameters[0], get(), get(), get(), get(), get()) }
    viewModel { parameters ->
        AppProfileViewModel(
            uid = parameters[0],
            packageName = parameters[1],
            getAppGroup = get(),
            getProfile = get(),
            getDefaultUmountModules = get(),
            setProfile = get(),
            getSepolicy = get(),
            setSepolicy = get(),
            controlApp = get(),
            validateSepolicy = get(),
        )
    }
    viewModelOf(::HomeViewModel)
    viewModelOf(::InstallViewModel)
    viewModelOf(::MainIntentViewModel)
    viewModelOf(::KernelFlashViewModel)
    viewModelOf(::SettingsViewModel)
    viewModelOf(::ModuleViewModel)
    viewModelOf(::SuperUserViewModel)
    viewModelOf(::SuSFSViewModel)
    viewModel { parameters -> ModuleRepoViewModel(get(), get(), get(), get(), get(), get(), get(), get(), get(), get(), parameters.getOrNull<String>()) }
    viewModel { parameters -> ModuleDetailViewModel(parameters[0], parameters[1], get(), get(), get(), get(), get(), get(), get()) }
    viewModelOf(::RepositorySourcesViewModel)
    viewModelOf(::TemplateViewModel)
    viewModel { parameters ->
        TemplateEditorViewModel(
            templateId = parameters[0],
            readOnly = parameters[1],
            isCreation = parameters[2],
            getTemplate = get(),
            saveTemplate = get(),
            deleteTemplate = get(),
        )
    }
    viewModelOf(::SulogViewModel)
    viewModelOf(::DynamicManagerViewModel)
    viewModelOf(::FlashViewModel)
    viewModelOf(::UmountManagerScreenViewModel)
    viewModel { parameters ->
        ExecuteModuleActionViewModel(
            moduleId = parameters[0],
            executeModuleAction = get(),
            saveModuleActionLog = get(),
        )
    }
}

val appModules = listOf(coreModule, repositoryModule, useCaseModule, viewModelModule)
