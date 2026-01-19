package com.vaultkit.security;

import com.vaultkit.data.db.DatabaseProvider;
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
public final class AppLockManager_Factory implements Factory<AppLockManager> {
  private final Provider<DatabaseProvider> databaseProvider;

  public AppLockManager_Factory(Provider<DatabaseProvider> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public AppLockManager get() {
    return newInstance(databaseProvider.get());
  }

  public static AppLockManager_Factory create(Provider<DatabaseProvider> databaseProvider) {
    return new AppLockManager_Factory(databaseProvider);
  }

  public static AppLockManager newInstance(DatabaseProvider databaseProvider) {
    return new AppLockManager(databaseProvider);
  }
}
