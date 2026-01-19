package com.vaultkit.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J*\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u001eJ\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020\u0019J\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$J\u000e\u0010&\u001a\u00020\u00192\u0006\u0010\'\u001a\u00020(J\u000e\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u0015J\u000e\u0010+\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u0015J\u000e\u0010,\u001a\u00020\u00192\u0006\u0010\'\u001a\u00020(J\u000e\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020 J\u000e\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2 = {"Lcom/vaultkit/viewmodel/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "settingsRepository", "Lcom/vaultkit/settings/SettingsRepository;", "authManager", "Lcom/vaultkit/security/AuthManager;", "databaseProvider", "Lcom/vaultkit/data/db/DatabaseProvider;", "backupManager", "Lcom/vaultkit/backup/BackupManager;", "biometricCrypto", "Lcom/vaultkit/security/BiometricCrypto;", "lockManager", "Lcom/vaultkit/security/AppLockManager;", "(Lcom/vaultkit/settings/SettingsRepository;Lcom/vaultkit/security/AuthManager;Lcom/vaultkit/data/db/DatabaseProvider;Lcom/vaultkit/backup/BackupManager;Lcom/vaultkit/security/BiometricCrypto;Lcom/vaultkit/security/AppLockManager;)V", "settings", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/vaultkit/settings/SettingsData;", "getSettings", "()Lkotlinx/coroutines/flow/StateFlow;", "canEnableBiometrics", "", "context", "Landroid/content/Context;", "changePin", "", "oldPin", "", "newPin", "onResult", "Lkotlin/Function1;", "createEncryptCipher", "Ljavax/crypto/Cipher;", "disableBiometrics", "exportBackup", "uri", "Landroid/net/Uri;", "importBackup", "setAutoLockSeconds", "value", "", "setBiometricsEnabled", "enabled", "setBlockScreenshots", "setClipboardClearSeconds", "storeBiometric", "cipher", "verifyPin", "pin", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.settings.SettingsRepository settingsRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.AuthManager authManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.data.db.DatabaseProvider databaseProvider = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.backup.BackupManager backupManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.BiometricCrypto biometricCrypto = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.AppLockManager lockManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vaultkit.settings.SettingsData> settings = null;
    
    @javax.inject.Inject()
    public SettingsViewModel(@org.jetbrains.annotations.NotNull()
    com.vaultkit.settings.SettingsRepository settingsRepository, @org.jetbrains.annotations.NotNull()
    com.vaultkit.security.AuthManager authManager, @org.jetbrains.annotations.NotNull()
    com.vaultkit.data.db.DatabaseProvider databaseProvider, @org.jetbrains.annotations.NotNull()
    com.vaultkit.backup.BackupManager backupManager, @org.jetbrains.annotations.NotNull()
    com.vaultkit.security.BiometricCrypto biometricCrypto, @org.jetbrains.annotations.NotNull()
    com.vaultkit.security.AppLockManager lockManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vaultkit.settings.SettingsData> getSettings() {
        return null;
    }
    
    public final void setAutoLockSeconds(long value) {
    }
    
    public final void setClipboardClearSeconds(long value) {
    }
    
    public final void setBlockScreenshots(boolean enabled) {
    }
    
    public final void setBiometricsEnabled(boolean enabled) {
    }
    
    public final void changePin(@org.jetbrains.annotations.NotNull()
    java.lang.String oldPin, @org.jetbrains.annotations.NotNull()
    java.lang.String newPin, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onResult) {
    }
    
    public final void exportBackup(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri) {
    }
    
    public final void importBackup(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri) {
    }
    
    public final boolean verifyPin(@org.jetbrains.annotations.NotNull()
    java.lang.String pin) {
        return false;
    }
    
    public final boolean canEnableBiometrics(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final javax.crypto.Cipher createEncryptCipher() {
        return null;
    }
    
    public final void storeBiometric(@org.jetbrains.annotations.NotNull()
    javax.crypto.Cipher cipher) {
    }
    
    public final void disableBiometrics() {
    }
}