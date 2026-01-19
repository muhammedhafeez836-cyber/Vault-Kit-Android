package com.vaultkit.data.repo;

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
public final class VaultRepository_Factory implements Factory<VaultRepository> {
  private final Provider<DatabaseProvider> databaseProvider;

  public VaultRepository_Factory(Provider<DatabaseProvider> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public VaultRepository get() {
    return newInstance(databaseProvider.get());
  }

  public static VaultRepository_Factory create(Provider<DatabaseProvider> databaseProvider) {
    return new VaultRepository_Factory(databaseProvider);
  }

  public static VaultRepository newInstance(DatabaseProvider databaseProvider) {
    return new VaultRepository(databaseProvider);
  }
}
