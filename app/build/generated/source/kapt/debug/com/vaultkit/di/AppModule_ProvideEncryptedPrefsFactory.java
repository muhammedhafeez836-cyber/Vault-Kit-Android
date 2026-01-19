package com.vaultkit.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppModule_ProvideEncryptedPrefsFactory implements Factory<SharedPreferences> {
  private final Provider<Context> contextProvider;

  public AppModule_ProvideEncryptedPrefsFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public SharedPreferences get() {
    return provideEncryptedPrefs(contextProvider.get());
  }

  public static AppModule_ProvideEncryptedPrefsFactory create(Provider<Context> contextProvider) {
    return new AppModule_ProvideEncryptedPrefsFactory(contextProvider);
  }

  public static SharedPreferences provideEncryptedPrefs(Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideEncryptedPrefs(context));
  }
}
