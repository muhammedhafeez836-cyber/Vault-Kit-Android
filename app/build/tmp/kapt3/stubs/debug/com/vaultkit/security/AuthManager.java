package com.vaultkit.security;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011J\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012J\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0012J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0012R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/vaultkit/security/AuthManager;", "", "prefs", "Landroid/content/SharedPreferences;", "crypto", "Lcom/vaultkit/security/CryptoManager;", "(Landroid/content/SharedPreferences;Lcom/vaultkit/security/CryptoManager;)V", "_pinSetFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "pinSetFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getPinSetFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "clearBiometricBlob", "", "getBiometricBlob", "Lkotlin/Pair;", "", "isPinSet", "setPin", "", "pin", "storeBiometricBlob", "encrypted", "iv", "verifyPin", "Companion", "app_debug"})
public final class AuthManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.SharedPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.CryptoManager crypto = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _pinSetFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> pinSetFlow = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SALT = "pin_salt";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_VERIFIER = "pin_verifier";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_BIOMETRIC_BLOB = "biometric_blob";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_BIOMETRIC_IV = "biometric_iv";
    @org.jetbrains.annotations.NotNull()
    public static final com.vaultkit.security.AuthManager.Companion Companion = null;
    
    @javax.inject.Inject()
    public AuthManager(@org.jetbrains.annotations.NotNull()
    android.content.SharedPreferences prefs, @org.jetbrains.annotations.NotNull()
    com.vaultkit.security.CryptoManager crypto) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getPinSetFlow() {
        return null;
    }
    
    public final boolean isPinSet() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final byte[] setPin(@org.jetbrains.annotations.NotNull()
    java.lang.String pin) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final byte[] verifyPin(@org.jetbrains.annotations.NotNull()
    java.lang.String pin) {
        return null;
    }
    
    public final void storeBiometricBlob(@org.jetbrains.annotations.NotNull()
    java.lang.String encrypted, @org.jetbrains.annotations.NotNull()
    java.lang.String iv) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.Pair<java.lang.String, java.lang.String> getBiometricBlob() {
        return null;
    }
    
    public final void clearBiometricBlob() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/vaultkit/security/AuthManager$Companion;", "", "()V", "KEY_BIOMETRIC_BLOB", "", "KEY_BIOMETRIC_IV", "KEY_SALT", "KEY_VERIFIER", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}