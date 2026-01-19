package com.vaultkit.viewmodel;

import com.vaultkit.backup.BackupManager;
import com.vaultkit.data.db.DatabaseProvider;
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<AuthManager> authManagerProvider;

  private final Provider<DatabaseProvider> databaseProvider;

  private final Provider<BackupManager> backupManagerProvider;

  private final Provider<BiometricCrypto> biometricCryptoProvider;

  private final Provider<AppLockManager> lockManagerProvider;

  public SettingsViewModel_Factory(Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<AuthManager> authManagerProvider, Provider<DatabaseProvider> databaseProvider,
      Provider<BackupManager> backupManagerProvider,
      Provider<BiometricCrypto> biometricCryptoProvider,
      Provider<AppLockManager> lockManagerProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.authManagerProvider = authManagerProvider;
    this.databaseProvider = databaseProvider;
    this.backupManagerProvider = backupManagerProvider;
    this.biometricCryptoProvider = biometricCryptoProvider;
    this.lockManagerProvider = lockManagerProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(settingsRepositoryProvider.get(), authManagerProvider.get(), databaseProvider.get(), backupManagerProvider.get(), biometricCryptoProvider.get(), lockManagerProvider.get());
  }

  public static SettingsViewModel_Factory create(
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<AuthManager> authManagerProvider, Provider<DatabaseProvider> databaseProvider,
      Provider<BackupManager> backupManagerProvider,
      Provider<BiometricCrypto> biometricCryptoProvider,
      Provider<AppLockManager> lockManagerProvider) {
    return new SettingsViewModel_Factory(settingsRepositoryProvider, authManagerProvider, databaseProvider, backupManagerProvider, biometricCryptoProvider, lockManagerProvider);
  }

  public static SettingsViewModel newInstance(SettingsRepository settingsRepository,
      AuthManager authManager, DatabaseProvider databaseProvider, BackupManager backupManager,
      BiometricCrypto biometricCrypto, AppLockManager lockManager) {
    return new SettingsViewModel(settingsRepository, authManager, databaseProvider, backupManager, biometricCrypto, lockManager);
  }
}
