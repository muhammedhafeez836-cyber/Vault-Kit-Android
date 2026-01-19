package com.vaultkit.viewmodel;

import com.vaultkit.security.AppLockManager;
import com.vaultkit.security.AuthManager;
import com.vaultkit.security.BiometricCrypto;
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
public final class LockViewModel_Factory implements Factory<LockViewModel> {
  private final Provider<AuthManager> authManagerProvider;

  private final Provider<AppLockManager> lockManagerProvider;

  private final Provider<BiometricCrypto> biometricCryptoProvider;

  public LockViewModel_Factory(Provider<AuthManager> authManagerProvider,
      Provider<AppLockManager> lockManagerProvider,
      Provider<BiometricCrypto> biometricCryptoProvider) {
    this.authManagerProvider = authManagerProvider;
    this.lockManagerProvider = lockManagerProvider;
    this.biometricCryptoProvider = biometricCryptoProvider;
  }

  @Override
  public LockViewModel get() {
    return newInstance(authManagerProvider.get(), lockManagerProvider.get(), biometricCryptoProvider.get());
  }

  public static LockViewModel_Factory create(Provider<AuthManager> authManagerProvider,
      Provider<AppLockManager> lockManagerProvider,
      Provider<BiometricCrypto> biometricCryptoProvider) {
    return new LockViewModel_Factory(authManagerProvider, lockManagerProvider, biometricCryptoProvider);
  }

  public static LockViewModel newInstance(AuthManager authManager, AppLockManager lockManager,
      BiometricCrypto biometricCrypto) {
    return new LockViewModel(authManager, lockManager, biometricCrypto);
  }
}
