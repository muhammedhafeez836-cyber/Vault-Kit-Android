package com.vaultkit.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/vaultkit/viewmodel/LockViewModel;", "Landroidx/lifecycle/ViewModel;", "authManager", "Lcom/vaultkit/security/AuthManager;", "lockManager", "Lcom/vaultkit/security/AppLockManager;", "biometricCrypto", "Lcom/vaultkit/security/BiometricCrypto;", "(Lcom/vaultkit/security/AuthManager;Lcom/vaultkit/security/AppLockManager;Lcom/vaultkit/security/BiometricCrypto;)V", "canUseBiometrics", "", "context", "Landroid/content/Context;", "createDecryptCipher", "Ljavax/crypto/Cipher;", "decryptPassphrase", "", "cipher", "unlockWithPassphrase", "", "passphrase", "unlockWithPin", "pin", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class LockViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.AuthManager authManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.AppLockManager lockManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.BiometricCrypto biometricCrypto = null;
    
    @javax.inject.Inject()
    public LockViewModel(@org.jetbrains.annotations.NotNull()
    com.vaultkit.security.AuthManager authManager, @org.jetbrains.annotations.NotNull()
    com.vaultkit.security.AppLockManager lockManager, @org.jetbrains.annotations.NotNull()
    com.vaultkit.security.BiometricCrypto biometricCrypto) {
        super();
    }
    
    public final boolean unlockWithPin(@org.jetbrains.annotations.NotNull()
    java.lang.String pin) {
        return false;
    }
    
    public final void unlockWithPassphrase(@org.jetbrains.annotations.NotNull()
    byte[] passphrase) {
    }
    
    public final boolean canUseBiometrics(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final javax.crypto.Cipher createDecryptCipher() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final byte[] decryptPassphrase(@org.jetbrains.annotations.NotNull()
    javax.crypto.Cipher cipher) {
        return null;
    }
}