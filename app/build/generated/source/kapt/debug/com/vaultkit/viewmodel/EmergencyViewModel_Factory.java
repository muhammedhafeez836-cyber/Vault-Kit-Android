package com.vaultkit.viewmodel;

import com.vaultkit.data.repo.VaultRepository;
import com.vaultkit.security.ClipboardHelper;
import com.vaultkit.settings.SettingsRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class EmergencyViewModel_Factory implements Factory<EmergencyViewModel> {
  private final Provider<VaultRepository> repositoryProvider;

  private final Provider<ClipboardHelper> clipboardHelperProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public EmergencyViewModel_Factory(Provider<VaultRepository> repositoryProvider,
      Provider<ClipboardHelper> clipboardHelperProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.repositoryProvider = repositoryProvider;
    this.clipboardHelperProvider = clipboardHelperProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public EmergencyViewModel get() {
    return newInstance(repositoryProvider.get(), clipboardHelperProvider.get(), settingsRepositoryProvider.get());
  }

  public static EmergencyViewModel_Factory create(Provider<VaultRepository> repositoryProvider,
      Provider<ClipboardHelper> clipboardHelperProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new EmergencyViewModel_Factory(repositoryProvider, clipboardHelperProvider, settingsRepositoryProvider);
  }

  public static EmergencyViewModel newInstance(VaultRepository repository,
      ClipboardHelper clipboardHelper, SettingsRepository settingsRepository) {
    return new EmergencyViewModel(repository, clipboardHelper, settingsRepository);
  }
}
