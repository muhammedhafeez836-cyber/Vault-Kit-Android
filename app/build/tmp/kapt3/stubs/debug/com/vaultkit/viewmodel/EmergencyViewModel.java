package com.vaultkit.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/vaultkit/viewmodel/EmergencyViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/vaultkit/data/repo/VaultRepository;", "clipboardHelper", "Lcom/vaultkit/security/ClipboardHelper;", "settingsRepository", "Lcom/vaultkit/settings/SettingsRepository;", "(Lcom/vaultkit/data/repo/VaultRepository;Lcom/vaultkit/security/ClipboardHelper;Lcom/vaultkit/settings/SettingsRepository;)V", "emergencyItems", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/vaultkit/data/model/VaultItemEntity;", "getEmergencyItems", "()Lkotlinx/coroutines/flow/StateFlow;", "settings", "Lcom/vaultkit/settings/SettingsData;", "copyToClipboard", "", "label", "", "text", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class EmergencyViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.ClipboardHelper clipboardHelper = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.settings.SettingsRepository settingsRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.vaultkit.data.model.VaultItemEntity>> emergencyItems = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vaultkit.settings.SettingsData> settings = null;
    
    @javax.inject.Inject()
    public EmergencyViewModel(@org.jetbrains.annotations.NotNull()
    com.vaultkit.data.repo.VaultRepository repository, @org.jetbrains.annotations.NotNull()
    com.vaultkit.security.ClipboardHelper clipboardHelper, @org.jetbrains.annotations.NotNull()
    com.vaultkit.settings.SettingsRepository settingsRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.vaultkit.data.model.VaultItemEntity>> getEmergencyItems() {
        return null;
    }
    
    public final void copyToClipboard(@org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.NotNull()
    java.lang.String text) {
    }
}