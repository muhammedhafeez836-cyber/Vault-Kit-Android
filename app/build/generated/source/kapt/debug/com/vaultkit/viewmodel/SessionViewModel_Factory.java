package com.vaultkit.viewmodel;

import com.vaultkit.security.AppLockManager;
import com.vaultkit.security.AuthManager;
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
public final class SessionViewModel_Factory implements Factory<SessionViewModel> {
  private final Provider<AuthManager> authManagerProvider;

  private final Provider<AppLockManager> lockManagerProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public SessionViewModel_Factory(Provider<AuthManager> authManagerProvider,
      Provider<AppLockManager> lockManagerProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.authManagerProvider = authManagerProvider;
    this.lockManagerProvider = lockManagerProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public SessionViewModel get() {
    return newInstance(authManagerProvider.get(), lockManagerProvider.get(), settingsRepositoryProvider.get());
  }

  public static SessionViewModel_Factory create(Provider<AuthManager> authManagerProvider,
      Provider<AppLockManager> lockManagerProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new SessionViewModel_Factory(authManagerProvider, lockManagerProvider, settingsRepositoryProvider);
  }

  public static SessionViewModel newInstance(AuthManager authManager, AppLockManager lockManager,
      SettingsRepository settingsRepository) {
    return new SessionViewModel(authManager, lockManager, settingsRepository);
  }
}
