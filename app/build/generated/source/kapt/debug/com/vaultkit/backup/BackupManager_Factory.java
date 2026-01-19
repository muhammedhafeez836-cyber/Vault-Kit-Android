package com.vaultkit.backup;

import android.content.Context;
import com.vaultkit.data.db.DatabaseProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class BackupManager_Factory implements Factory<BackupManager> {
  private final Provider<Context> contextProvider;

  private final Provider<DatabaseProvider> databaseProvider;

  public BackupManager_Factory(Provider<Context> contextProvider,
      Provider<DatabaseProvider> databaseProvider) {
    this.contextProvider = contextProvider;
    this.databaseProvider = databaseProvider;
  }

  @Override
  public BackupManager get() {
    return newInstance(contextProvider.get(), databaseProvider.get());
  }

  public static BackupManager_Factory create(Provider<Context> contextProvider,
      Provider<DatabaseProvider> databaseProvider) {
    return new BackupManager_Factory(contextProvider, databaseProvider);
  }

  public static BackupManager newInstance(Context context, DatabaseProvider databaseProvider) {
    return new BackupManager(context, databaseProvider);
  }
}
