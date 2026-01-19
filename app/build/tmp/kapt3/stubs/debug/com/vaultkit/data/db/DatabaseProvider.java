package com.vaultkit.data.db;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/vaultkit/data/db/DatabaseProvider;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "database", "Lcom/vaultkit/data/db/VaultDatabase;", "close", "", "getDatabase", "open", "passphrase", "", "rekey", "newPassphrase", "Companion", "app_debug"})
public final class DatabaseProvider {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.Nullable()
    private com.vaultkit.data.db.VaultDatabase database;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String DB_NAME = "vaultkit.db";
    @org.jetbrains.annotations.NotNull()
    public static final com.vaultkit.data.db.DatabaseProvider.Companion Companion = null;
    
    @javax.inject.Inject()
    public DatabaseProvider(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.vaultkit.data.db.VaultDatabase open(@org.jetbrains.annotations.NotNull()
    byte[] passphrase) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.vaultkit.data.db.VaultDatabase getDatabase() {
        return null;
    }
    
    public final void close() {
    }
    
    public final void rekey(@org.jetbrains.annotations.NotNull()
    byte[] newPassphrase) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/vaultkit/data/db/DatabaseProvider$Companion;", "", "()V", "DB_NAME", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}