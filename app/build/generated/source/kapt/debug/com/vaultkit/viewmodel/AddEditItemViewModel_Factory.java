package com.vaultkit.viewmodel;

import android.content.Context;
import androidx.lifecycle.SavedStateHandle;
import com.vaultkit.data.repo.VaultRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class AddEditItemViewModel_Factory implements Factory<AddEditItemViewModel> {
  private final Provider<VaultRepository> repositoryProvider;

  private final Provider<Context> contextProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public AddEditItemViewModel_Factory(Provider<VaultRepository> repositoryProvider,
      Provider<Context> contextProvider, Provider<SavedStateHandle> savedStateHandleProvider) {
    this.repositoryProvider = repositoryProvider;
    this.contextProvider = contextProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public AddEditItemViewModel get() {
    return newInstance(repositoryProvider.get(), contextProvider.get(), savedStateHandleProvider.get());
  }

  public static AddEditItemViewModel_Factory create(Provider<VaultRepository> repositoryProvider,
      Provider<Context> contextProvider, Provider<SavedStateHandle> savedStateHandleProvider) {
    return new AddEditItemViewModel_Factory(repositoryProvider, contextProvider, savedStateHandleProvider);
  }

  public static AddEditItemViewModel newInstance(VaultRepository repository, Context context,
      SavedStateHandle savedStateHandle) {
    return new AddEditItemViewModel(repository, context, savedStateHandle);
  }
}
