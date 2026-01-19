package com.vaultkit.viewmodel;

import com.vaultkit.data.repo.VaultRepository;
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
public final class ItemListViewModel_Factory implements Factory<ItemListViewModel> {
  private final Provider<VaultRepository> repositoryProvider;

  public ItemListViewModel_Factory(Provider<VaultRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ItemListViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ItemListViewModel_Factory create(Provider<VaultRepository> repositoryProvider) {
    return new ItemListViewModel_Factory(repositoryProvider);
  }

  public static ItemListViewModel newInstance(VaultRepository repository) {
    return new ItemListViewModel(repository);
  }
}
