package com.vaultkit.backup;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010B\u0019\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/vaultkit/backup/BackupManager;", "", "context", "Landroid/content/Context;", "databaseProvider", "Lcom/vaultkit/data/db/DatabaseProvider;", "(Landroid/content/Context;Lcom/vaultkit/data/db/DatabaseProvider;)V", "exportBackup", "", "targetUri", "Landroid/net/Uri;", "importBackup", "sourceUri", "persistReadPermission", "uri", "Companion", "IntentFlags", "app_debug"})
public final class BackupManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.data.db.DatabaseProvider databaseProvider = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String DB_NAME = "vaultkit.db";
    @org.jetbrains.annotations.NotNull()
    public static final com.vaultkit.backup.BackupManager.Companion Companion = null;
    
    @javax.inject.Inject()
    public BackupManager(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.vaultkit.data.db.DatabaseProvider databaseProvider) {
        super();
    }
    
    public final void exportBackup(@org.jetbrains.annotations.NotNull()
    android.net.Uri targetUri) {
    }
    
    public final void importBackup(@org.jetbrains.annotations.NotNull()
    android.net.Uri sourceUri) {
    }
    
    public final void persistReadPermission(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/vaultkit/backup/BackupManager$Companion;", "", "()V", "DB_NAME", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u00c2\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/vaultkit/backup/BackupManager$IntentFlags;", "", "()V", "READ", "", "app_debug"})
    static final class IntentFlags {
        public static final int READ = android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION;
        @org.jetbrains.annotations.NotNull()
        public static final com.vaultkit.backup.BackupManager.IntentFlags INSTANCE = null;
        
        private IntentFlags() {
            super();
        }
    }
}