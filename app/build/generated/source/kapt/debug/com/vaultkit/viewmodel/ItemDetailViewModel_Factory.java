package com.vaultkit.viewmodel;

import androidx.lifecycle.SavedStateHandle;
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
public final class ItemDetailViewModel_Factory implements Factory<ItemDetailViewModel> {
  private final Provider<VaultRepository> repositoryProvider;

  private final Provider<ClipboardHelper> clipboardHelperProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public ItemDetailViewModel_Factory(Provider<VaultRepository> repositoryProvider,
      Provider<ClipboardHelper> clipboardHelperProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.repositoryProvider = repositoryProvider;
    this.clipboardHelperProvider = clipboardHelperProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public ItemDetailViewModel get() {
    return newInstance(repositoryProvider.get(), clipboardHelperProvider.get(), settingsRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static ItemDetailViewModel_Factory create(Provider<VaultRepository> repositoryProvider,
      Provider<ClipboardHelper> clipboardHelperProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new ItemDetailViewModel_Factory(repositoryProvider, clipboardHelperProvider, settingsRepositoryProvider, savedStateHandleProvider);
  }

  public static ItemDetailViewModel newInstance(VaultRepository repository,
      ClipboardHelper clipboardHelper, SettingsRepository settingsRepository,
      SavedStateHandle savedStateHandle) {
    return new ItemDetailViewModel(repository, clipboardHelper, settingsRepository, savedStateHandle);
  }
}
