package com.vaultkit.security;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class BiometricCrypto_Factory implements Factory<BiometricCrypto> {
  private final Provider<AuthManager> authManagerProvider;

  public BiometricCrypto_Factory(Provider<AuthManager> authManagerProvider) {
    this.authManagerProvider = authManagerProvider;
  }

  @Override
  public BiometricCrypto get() {
    return newInstance(authManagerProvider.get());
  }

  public static BiometricCrypto_Factory create(Provider<AuthManager> authManagerProvider) {
    return new BiometricCrypto_Factory(authManagerProvider);
  }

  public static BiometricCrypto newInstance(AuthManager authManager) {
    return new BiometricCrypto(authManager);
  }
}
