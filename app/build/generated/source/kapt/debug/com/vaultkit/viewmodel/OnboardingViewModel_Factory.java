package com.vaultkit.viewmodel;

import com.vaultkit.security.AppLockManager;
import com.vaultkit.security.AuthManager;
import com.vaultkit.security.BiometricCrypto;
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
public final class OnboardingViewModel_Factory implements Factory<OnboardingViewModel> {
  private final Provider<AuthManager> authManagerProvider;

  private final Provider<AppLockManager> lockManagerProvider;

  private final Provider<BiometricCrypto> biometricCryptoProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public OnboardingViewModel_Factory(Provider<AuthManager> authManagerProvider,
      Provider<AppLockManager> lockManagerProvider,
      Provider<BiometricCrypto> biometricCryptoProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.authManagerProvider = authManagerProvider;
    this.lockManagerProvider = lockManagerProvider;
    this.biometricCryptoProvider = biometricCryptoProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public OnboardingViewModel get() {
    return newInstance(authManagerProvider.get(), lockManagerProvider.get(), biometricCryptoProvider.get(), settingsRepositoryProvider.get());
  }

  public static OnboardingViewModel_Factory create(Provider<AuthManager> authManagerProvider,
      Provider<AppLockManager> lockManagerProvider,
      Provider<BiometricCrypto> biometricCryptoProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new OnboardingViewModel_Factory(authManagerProvider, lockManagerProvider, biometricCryptoProvider, settingsRepositoryProvider);
  }

  public static OnboardingViewModel newInstance(AuthManager authManager, AppLockManager lockManager,
      BiometricCrypto biometricCrypto, SettingsRepository settingsRepository) {
    return new OnboardingViewModel(authManager, lockManager, biometricCrypto, settingsRepository);
  }
}
