package com.vaultkit.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\u0007"}, d2 = {"Lcom/vaultkit/data/db/VaultDatabase;", "Landroidx/room/RoomDatabase;", "()V", "attachmentDao", "Lcom/vaultkit/data/dao/AttachmentDao;", "vaultItemDao", "Lcom/vaultkit/data/dao/VaultItemDao;", "app_debug"})
@androidx.room.Database(entities = {com.vaultkit.data.model.VaultItemEntity.class, com.vaultkit.data.model.AttachmentEntity.class}, version = 1, exportSchema = false)
@androidx.room.TypeConverters(value = {com.vaultkit.data.db.Converters.class})
public abstract class VaultDatabase extends androidx.room.RoomDatabase {
    
    public VaultDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.vaultkit.data.dao.VaultItemDao vaultItemDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.vaultkit.data.dao.AttachmentDao attachmentDao();
}