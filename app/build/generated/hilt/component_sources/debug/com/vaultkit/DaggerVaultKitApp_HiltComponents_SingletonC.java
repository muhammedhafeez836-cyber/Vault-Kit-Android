package com.vaultkit;

import android.app.Activity;
import android.app.Service;
import android.content.SharedPreferences;
import android.view.View;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.vaultkit.backup.BackupManager;
import com.vaultkit.data.db.DatabaseProvider;
import com.vaultkit.data.repo.VaultRepository;
import com.vaultkit.di.AppModule_ProvideCryptoManagerFactory;
import com.vaultkit.di.AppModule_ProvideDataStoreFactory;
import com.vaultkit.di.AppModule_ProvideEncryptedPrefsFactory;
import com.vaultkit.security.AppLockManager;
import com.vaultkit.security.AuthManager;
import com.vaultkit.security.BiometricCrypto;
import com.vaultkit.security.ClipboardHelper;
import com.vaultkit.security.CryptoManager;
import com.vaultkit.settings.SettingsRepository;
import com.vaultkit.viewmodel.AddEditItemViewModel;
import com.vaultkit.viewmodel.AddEditItemViewModel_HiltModules;
import com.vaultkit.viewmodel.EmergencyViewModel;
import com.vaultkit.viewmodel.EmergencyViewModel_HiltModules;
import com.vaultkit.viewmodel.HomeViewModel;
import com.vaultkit.viewmodel.HomeViewModel_HiltModules;
import com.vaultkit.viewmodel.ItemDetailViewModel;
import com.vaultkit.viewmodel.ItemDetailViewModel_HiltModules;
import com.vaultkit.viewmodel.ItemListViewModel;
import com.vaultkit.viewmodel.ItemListViewModel_HiltModules;
import com.vaultkit.viewmodel.LockViewModel;
import com.vaultkit.viewmodel.LockViewModel_HiltModules;
import com.vaultkit.viewmodel.OnboardingViewModel;
import com.vaultkit.viewmodel.OnboardingViewModel_HiltModules;
import com.vaultkit.viewmodel.SessionViewModel;
import com.vaultkit.viewmodel.SessionViewModel_HiltModules;
import com.vaultkit.viewmodel.SettingsViewModel;
import com.vaultkit.viewmodel.SettingsViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerVaultKitApp_HiltComponents_SingletonC {
  private DaggerVaultKitApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public VaultKitApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements VaultKitApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public VaultKitApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements VaultKitApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public VaultKitApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements VaultKitApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public VaultKitApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements VaultKitApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public VaultKitApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements VaultKitApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public VaultKitApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements VaultKitApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public VaultKitApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements VaultKitApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public VaultKitApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends VaultKitApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends VaultKitApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends VaultKitApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends VaultKitApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
      injectMainActivity2(mainActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(9).put(LazyClassKeyProvider.com_vaultkit_viewmodel_AddEditItemViewModel, AddEditItemViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vaultkit_viewmodel_EmergencyViewModel, EmergencyViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vaultkit_viewmodel_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vaultkit_viewmodel_ItemDetailViewModel, ItemDetailViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vaultkit_viewmodel_ItemListViewModel, ItemListViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vaultkit_viewmodel_LockViewModel, LockViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vaultkit_viewmodel_OnboardingViewModel, OnboardingViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vaultkit_viewmodel_SessionViewModel, SessionViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vaultkit_viewmodel_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @CanIgnoreReturnValue
    private MainActivity injectMainActivity2(MainActivity instance) {
      MainActivity_MembersInjector.injectSettingsRepository(instance, singletonCImpl.settingsRepositoryProvider.get());
      MainActivity_MembersInjector.injectLockManager(instance, singletonCImpl.appLockManagerProvider.get());
      return instance;
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_vaultkit_viewmodel_AddEditItemViewModel = "com.vaultkit.viewmodel.AddEditItemViewModel";

      static String com_vaultkit_viewmodel_LockViewModel = "com.vaultkit.viewmodel.LockViewModel";

      static String com_vaultkit_viewmodel_EmergencyViewModel = "com.vaultkit.viewmodel.EmergencyViewModel";

      static String com_vaultkit_viewmodel_OnboardingViewModel = "com.vaultkit.viewmodel.OnboardingViewModel";

      static String com_vaultkit_viewmodel_HomeViewModel = "com.vaultkit.viewmodel.HomeViewModel";

      static String com_vaultkit_viewmodel_ItemListViewModel = "com.vaultkit.viewmodel.ItemListViewModel";

      static String com_vaultkit_viewmodel_SessionViewModel = "com.vaultkit.viewmodel.SessionViewModel";

      static String com_vaultkit_viewmodel_ItemDetailViewModel = "com.vaultkit.viewmodel.ItemDetailViewModel";

      static String com_vaultkit_viewmodel_SettingsViewModel = "com.vaultkit.viewmodel.SettingsViewModel";

      @KeepFieldType
      AddEditItemViewModel com_vaultkit_viewmodel_AddEditItemViewModel2;

      @KeepFieldType
      LockViewModel com_vaultkit_viewmodel_LockViewModel2;

      @KeepFieldType
      EmergencyViewModel com_vaultkit_viewmodel_EmergencyViewModel2;

      @KeepFieldType
      OnboardingViewModel com_vaultkit_viewmodel_OnboardingViewModel2;

      @KeepFieldType
      HomeViewModel com_vaultkit_viewmodel_HomeViewModel2;

      @KeepFieldType
      ItemListViewModel com_vaultkit_viewmodel_ItemListViewModel2;

      @KeepFieldType
      SessionViewModel com_vaultkit_viewmodel_SessionViewModel2;

      @KeepFieldType
      ItemDetailViewModel com_vaultkit_viewmodel_ItemDetailViewModel2;

      @KeepFieldType
      SettingsViewModel com_vaultkit_viewmodel_SettingsViewModel2;
    }
  }

  private static final class ViewModelCImpl extends VaultKitApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AddEditItemViewModel> addEditItemViewModelProvider;

    private Provider<EmergencyViewModel> emergencyViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<ItemDetailViewModel> itemDetailViewModelProvider;

    private Provider<ItemListViewModel> itemListViewModelProvider;

    private Provider<LockViewModel> lockViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<SessionViewModel> sessionViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.addEditItemViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.emergencyViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.itemDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.itemListViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.lockViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.sessionViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(9).put(LazyClassKeyProvider.com_vaultkit_viewmodel_AddEditItemViewModel, ((Provider) addEditItemViewModelProvider)).put(LazyClassKeyProvider.com_vaultkit_viewmodel_EmergencyViewModel, ((Provider) emergencyViewModelProvider)).put(LazyClassKeyProvider.com_vaultkit_viewmodel_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_vaultkit_viewmodel_ItemDetailViewModel, ((Provider) itemDetailViewModelProvider)).put(LazyClassKeyProvider.com_vaultkit_viewmodel_ItemListViewModel, ((Provider) itemListViewModelProvider)).put(LazyClassKeyProvider.com_vaultkit_viewmodel_LockViewModel, ((Provider) lockViewModelProvider)).put(LazyClassKeyProvider.com_vaultkit_viewmodel_OnboardingViewModel, ((Provider) onboardingViewModelProvider)).put(LazyClassKeyProvider.com_vaultkit_viewmodel_SessionViewModel, ((Provider) sessionViewModelProvider)).put(LazyClassKeyProvider.com_vaultkit_viewmodel_SettingsViewModel, ((Provider) settingsViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_vaultkit_viewmodel_EmergencyViewModel = "com.vaultkit.viewmodel.EmergencyViewModel";

      static String com_vaultkit_viewmodel_LockViewModel = "com.vaultkit.viewmodel.LockViewModel";

      static String com_vaultkit_viewmodel_SessionViewModel = "com.vaultkit.viewmodel.SessionViewModel";

      static String com_vaultkit_viewmodel_ItemListViewModel = "com.vaultkit.viewmodel.ItemListViewModel";

      static String com_vaultkit_viewmodel_OnboardingViewModel = "com.vaultkit.viewmodel.OnboardingViewModel";

      static String com_vaultkit_viewmodel_HomeViewModel = "com.vaultkit.viewmodel.HomeViewModel";

      static String com_vaultkit_viewmodel_AddEditItemViewModel = "com.vaultkit.viewmodel.AddEditItemViewModel";

      static String com_vaultkit_viewmodel_ItemDetailViewModel = "com.vaultkit.viewmodel.ItemDetailViewModel";

      static String com_vaultkit_viewmodel_SettingsViewModel = "com.vaultkit.viewmodel.SettingsViewModel";

      @KeepFieldType
      EmergencyViewModel com_vaultkit_viewmodel_EmergencyViewModel2;

      @KeepFieldType
      LockViewModel com_vaultkit_viewmodel_LockViewModel2;

      @KeepFieldType
      SessionViewModel com_vaultkit_viewmodel_SessionViewModel2;

      @KeepFieldType
      ItemListViewModel com_vaultkit_viewmodel_ItemListViewModel2;

      @KeepFieldType
      OnboardingViewModel com_vaultkit_viewmodel_OnboardingViewModel2;

      @KeepFieldType
      HomeViewModel com_vaultkit_viewmodel_HomeViewModel2;

      @KeepFieldType
      AddEditItemViewModel com_vaultkit_viewmodel_AddEditItemViewModel2;

      @KeepFieldType
      ItemDetailViewModel com_vaultkit_viewmodel_ItemDetailViewModel2;

      @KeepFieldType
      SettingsViewModel com_vaultkit_viewmodel_SettingsViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.vaultkit.viewmodel.AddEditItemViewModel 
          return (T) new AddEditItemViewModel(singletonCImpl.vaultRepositoryProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), viewModelCImpl.savedStateHandle);

          case 1: // com.vaultkit.viewmodel.EmergencyViewModel 
          return (T) new EmergencyViewModel(singletonCImpl.vaultRepositoryProvider.get(), singletonCImpl.clipboardHelperProvider.get(), singletonCImpl.settingsRepositoryProvider.get());

          case 2: // com.vaultkit.viewmodel.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.vaultRepositoryProvider.get());

          case 3: // com.vaultkit.viewmodel.ItemDetailViewModel 
          return (T) new ItemDetailViewModel(singletonCImpl.vaultRepositoryProvider.get(), singletonCImpl.clipboardHelperProvider.get(), singletonCImpl.settingsRepositoryProvider.get(), viewModelCImpl.savedStateHandle);

          case 4: // com.vaultkit.viewmodel.ItemListViewModel 
          return (T) new ItemListViewModel(singletonCImpl.vaultRepositoryProvider.get());

          case 5: // com.vaultkit.viewmodel.LockViewModel 
          return (T) new LockViewModel(singletonCImpl.authManagerProvider.get(), singletonCImpl.appLockManagerProvider.get(), singletonCImpl.biometricCryptoProvider.get());

          case 6: // com.vaultkit.viewmodel.OnboardingViewModel 
          return (T) new OnboardingViewModel(singletonCImpl.authManagerProvider.get(), singletonCImpl.appLockManagerProvider.get(), singletonCImpl.biometricCryptoProvider.get(), singletonCImpl.settingsRepositoryProvider.get());

          case 7: // com.vaultkit.viewmodel.SessionViewModel 
          return (T) new SessionViewModel(singletonCImpl.authManagerProvider.get(), singletonCImpl.appLockManagerProvider.get(), singletonCImpl.settingsRepositoryProvider.get());

          case 8: // com.vaultkit.viewmodel.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.settingsRepositoryProvider.get(), singletonCImpl.authManagerProvider.get(), singletonCImpl.databaseProvider.get(), singletonCImpl.backupManagerProvider.get(), singletonCImpl.biometricCryptoProvider.get(), singletonCImpl.appLockManagerProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends VaultKitApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends VaultKitApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends VaultKitApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<DataStore<Preferences>> provideDataStoreProvider;

    private Provider<SettingsRepository> settingsRepositoryProvider;

    private Provider<DatabaseProvider> databaseProvider;

    private Provider<AppLockManager> appLockManagerProvider;

    private Provider<VaultRepository> vaultRepositoryProvider;

    private Provider<ClipboardHelper> clipboardHelperProvider;

    private Provider<SharedPreferences> provideEncryptedPrefsProvider;

    private Provider<CryptoManager> provideCryptoManagerProvider;

    private Provider<AuthManager> authManagerProvider;

    private Provider<BiometricCrypto> biometricCryptoProvider;

    private Provider<BackupManager> backupManagerProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideDataStoreProvider = DoubleCheck.provider(new SwitchingProvider<DataStore<Preferences>>(singletonCImpl, 1));
      this.settingsRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<SettingsRepository>(singletonCImpl, 0));
      this.databaseProvider = DoubleCheck.provider(new SwitchingProvider<DatabaseProvider>(singletonCImpl, 3));
      this.appLockManagerProvider = DoubleCheck.provider(new SwitchingProvider<AppLockManager>(singletonCImpl, 2));
      this.vaultRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<VaultRepository>(singletonCImpl, 4));
      this.clipboardHelperProvider = DoubleCheck.provider(new SwitchingProvider<ClipboardHelper>(singletonCImpl, 5));
      this.provideEncryptedPrefsProvider = DoubleCheck.provider(new SwitchingProvider<SharedPreferences>(singletonCImpl, 7));
      this.provideCryptoManagerProvider = DoubleCheck.provider(new SwitchingProvider<CryptoManager>(singletonCImpl, 8));
      this.authManagerProvider = DoubleCheck.provider(new SwitchingProvider<AuthManager>(singletonCImpl, 6));
      this.biometricCryptoProvider = DoubleCheck.provider(new SwitchingProvider<BiometricCrypto>(singletonCImpl, 9));
      this.backupManagerProvider = DoubleCheck.provider(new SwitchingProvider<BackupManager>(singletonCImpl, 10));
    }

    @Override
    public void injectVaultKitApp(VaultKitApp vaultKitApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.vaultkit.settings.SettingsRepository 
          return (T) new SettingsRepository(singletonCImpl.provideDataStoreProvider.get());

          case 1: // androidx.datastore.core.DataStore<androidx.datastore.preferences.core.Preferences> 
          return (T) AppModule_ProvideDataStoreFactory.provideDataStore(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.vaultkit.security.AppLockManager 
          return (T) new AppLockManager(singletonCImpl.databaseProvider.get());

          case 3: // com.vaultkit.data.db.DatabaseProvider 
          return (T) new DatabaseProvider(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // com.vaultkit.data.repo.VaultRepository 
          return (T) new VaultRepository(singletonCImpl.databaseProvider.get());

          case 5: // com.vaultkit.security.ClipboardHelper 
          return (T) new ClipboardHelper(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 6: // com.vaultkit.security.AuthManager 
          return (T) new AuthManager(singletonCImpl.provideEncryptedPrefsProvider.get(), singletonCImpl.provideCryptoManagerProvider.get());

          case 7: // android.content.SharedPreferences 
          return (T) AppModule_ProvideEncryptedPrefsFactory.provideEncryptedPrefs(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 8: // com.vaultkit.security.CryptoManager 
          return (T) AppModule_ProvideCryptoManagerFactory.provideCryptoManager();

          case 9: // com.vaultkit.security.BiometricCrypto 
          return (T) new BiometricCrypto(singletonCImpl.authManagerProvider.get());

          case 10: // com.vaultkit.backup.BackupManager 
          return (T) new BackupManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.databaseProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
