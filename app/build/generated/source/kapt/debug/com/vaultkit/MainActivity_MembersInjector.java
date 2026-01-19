package com.vaultkit;

import com.vaultkit.security.AppLockManager;
import com.vaultkit.settings.SettingsRepository;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<AppLockManager> lockManagerProvider;

  public MainActivity_MembersInjector(Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<AppLockManager> lockManagerProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.lockManagerProvider = lockManagerProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<AppLockManager> lockManagerProvider) {
    return new MainActivity_MembersInjector(settingsRepositoryProvider, lockManagerProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectSettingsRepository(instance, settingsRepositoryProvider.get());
    injectLockManager(instance, lockManagerProvider.get());
  }

  @InjectedFieldSignature("com.vaultkit.MainActivity.settingsRepository")
  public static void injectSettingsRepository(MainActivity instance,
      SettingsRepository settingsRepository) {
    instance.settingsRepository = settingsRepository;
  }

  @InjectedFieldSignature("com.vaultkit.MainActivity.lockManager")
  public static void injectLockManager(MainActivity instance, AppLockManager lockManager) {
    instance.lockManager = lockManager;
  }
}
