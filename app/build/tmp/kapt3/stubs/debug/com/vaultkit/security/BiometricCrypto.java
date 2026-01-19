package com.vaultkit.security;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/vaultkit/security/BiometricCrypto;", "", "authManager", "Lcom/vaultkit/security/AuthManager;", "(Lcom/vaultkit/security/AuthManager;)V", "createDecryptCipher", "Ljavax/crypto/Cipher;", "iv", "", "createEncryptCipher", "decryptPassphrase", "cipher", "encryptAndStorePassphrase", "", "passphrase", "getOrCreateKey", "Ljavax/crypto/SecretKey;", "isBiometricAvailable", "", "context", "Landroid/content/Context;", "loadIv", "Companion", "app_debug"})
public final class BiometricCrypto {
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.security.AuthManager authManager = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String ANDROID_KEYSTORE = "AndroidKeyStore";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_NAME = "vaultkit_biometric_key";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TRANSFORMATION = "AES/GCM/NoPadding";
    @org.jetbrains.annotations.NotNull()
    public static final com.vaultkit.security.BiometricCrypto.Companion Companion = null;
    
    @javax.inject.Inject()
    public BiometricCrypto(@org.jetbrains.annotations.NotNull()
    com.vaultkit.security.AuthManager authManager) {
        super();
    }
    
    public final boolean isBiometricAvailable(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final javax.crypto.Cipher createEncryptCipher() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final javax.crypto.Cipher createDecryptCipher(@org.jetbrains.annotations.NotNull()
    byte[] iv) {
        return null;
    }
    
    public final void encryptAndStorePassphrase(@org.jetbrains.annotations.NotNull()
    byte[] passphrase, @org.jetbrains.annotations.NotNull()
    javax.crypto.Cipher cipher) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final byte[] decryptPassphrase(@org.jetbrains.annotations.NotNull()
    javax.crypto.Cipher cipher) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final byte[] loadIv() {
        return null;
    }
    
    private final javax.crypto.SecretKey getOrCreateKey() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/vaultkit/security/BiometricCrypto$Companion;", "", "()V", "ANDROID_KEYSTORE", "", "KEY_NAME", "TRANSFORMATION", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}