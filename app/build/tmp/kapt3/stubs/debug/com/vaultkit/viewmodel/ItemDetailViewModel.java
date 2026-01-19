package com.vaultkit.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fJ\u0014\u0010\u001a\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001cJ\u0006\u0010\u001d\u001a\u00020\u0017J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0006\u0010!\u001a\u00020\u0017J\u0006\u0010\"\u001a\u00020\u0017R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006#"}, d2 = {"Lcom/vaultkit/viewmodel/ItemDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/vaultkit/data/repo/VaultRepository;", "clipboardHelper", "Lcom/vaultkit/security/ClipboardHelper;", "settingsRepository", "Lcom/vaultkit/settings/SettingsRepository;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Lcom/vaultkit/data/repo/VaultRepository;Lcom/vaultkit/security/ClipboardHelper;Lcom/vaultkit/settings/SettingsRepository;Landroidx/lifecycle/SavedStateHandle;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/vaultkit/data/model/VaultItemWithAttachments;", "itemId", "", "settings", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/vaultkit/settings/SettingsData;", "state", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "copyToClipboard", "", "label", "text", "delete", "onDone", "Lkotlin/Function0;", "refresh", "save", "item", "Lcom/vaultkit/data/model/VaultItemEntity;", "toggleEmergency", "togglePinned", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ItemDetailViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.data.repo.VaultRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.ClipboardHelper clipboardHelper = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.settings.SettingsRepository settingsRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String itemId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.vaultkit.data.model.VaultItemWithAttachments> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vaultkit.data.model.VaultItemWithAttachments> state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vaultkit.settings.SettingsData> settings = null;
    
    @javax.inject.Inject()
    public ItemDetailViewModel(@org.jetbrains.annotations.NotNull()
    com.vaultkit.data.repo.VaultRepository repository, @org.jetbrains.annotations.NotNull()
    com.vaultkit.security.ClipboardHelper clipboardHelper, @org.jetbrains.annotations.NotNull()
    com.vaultkit.settings.SettingsRepository settingsRepository, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vaultkit.data.model.VaultItemWithAttachments> getState() {
        return null;
    }
    
    public final void refresh() {
    }
    
    public final void togglePinned() {
    }
    
    public final void toggleEmergency() {
    }
    
    public final void delete(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
    
    public final void copyToClipboard(@org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.NotNull()
    java.lang.String text) {
    }
    
    private final void save(com.vaultkit.data.model.VaultItemEntity item) {
    }
}