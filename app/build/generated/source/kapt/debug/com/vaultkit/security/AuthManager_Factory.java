package com.vaultkit.security;

import android.content.SharedPreferences;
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
public final class AuthManager_Factory implements Factory<AuthManager> {
  private final Provider<SharedPreferences> prefsProvider;

  private final Provider<CryptoManager> cryptoProvider;

  public AuthManager_Factory(Provider<SharedPreferences> prefsProvider,
      Provider<CryptoManager> cryptoProvider) {
    this.prefsProvider = prefsProvider;
    this.cryptoProvider = cryptoProvider;
  }

  @Override
  public AuthManager get() {
    return newInstance(prefsProvider.get(), cryptoProvider.get());
  }

  public static AuthManager_Factory create(Provider<SharedPreferences> prefsProvider,
      Provider<CryptoManager> cryptoProvider) {
    return new AuthManager_Factory(prefsProvider, cryptoProvider);
  }

  public static AuthManager newInstance(SharedPreferences prefs, CryptoManager crypto) {
    return new AuthManager(prefs, crypto);
  }
}
