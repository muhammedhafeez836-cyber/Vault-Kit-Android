package com.vaultkit.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u000eJ\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/vaultkit/viewmodel/OnboardingViewModel;", "Landroidx/lifecycle/ViewModel;", "authManager", "Lcom/vaultkit/security/AuthManager;", "lockManager", "Lcom/vaultkit/security/AppLockManager;", "biometricCrypto", "Lcom/vaultkit/security/BiometricCrypto;", "settingsRepository", "Lcom/vaultkit/settings/SettingsRepository;", "(Lcom/vaultkit/security/AuthManager;Lcom/vaultkit/security/AppLockManager;Lcom/vaultkit/security/BiometricCrypto;Lcom/vaultkit/settings/SettingsRepository;)V", "lastPassphrase", "", "completeOnboarding", "", "createEncryptCipher", "Ljavax/crypto/Cipher;", "createVault", "pin", "", "disableBiometrics", "enableBiometricsWithCipher", "cipher", "isBiometricAvailable", "", "context", "Landroid/content/Context;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class OnboardingViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.AuthManager authManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.AppLockManager lockManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.BiometricCrypto biometricCrypto = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.settings.SettingsRepository settingsRepository = null;
    @org.jetbrains.annotations.Nullable()
    private byte[] lastPassphrase;
    
    @javax.inject.Inject()
    public OnboardingViewModel(@org.jetbrains.annotations.NotNull()
    com.vaultkit.security.AuthManager authManager, @org.jetbrains.annotations.NotNull()
    com.vaultkit.security.AppLockManager lockManager, @org.jetbrains.annotations.NotNull()
    com.vaultkit.security.BiometricCrypto biometricCrypto, @org.jetbrains.annotations.NotNull()
    com.vaultkit.settings.SettingsRepository settingsRepository) {
        super();
    }
    
    public final void createVault(@org.jetbrains.annotations.NotNull()
    java.lang.String pin) {
    }
    
    public final void enableBiometricsWithCipher(@org.jetbrains.annotations.NotNull()
    javax.crypto.Cipher cipher) {
    }
    
    public final void disableBiometrics() {
    }
    
    public final void completeOnboarding() {
    }
    
    public final boolean isBiometricAvailable(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final javax.crypto.Cipher createEncryptCipher() {
        return null;
    }
}