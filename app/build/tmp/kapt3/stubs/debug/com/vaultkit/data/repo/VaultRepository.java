package com.vaultkit.data.repo;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0016J\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00190\u0018J$\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u001e"}, d2 = {"Lcom/vaultkit/data/repo/VaultRepository;", "", "databaseProvider", "Lcom/vaultkit/data/db/DatabaseProvider;", "(Lcom/vaultkit/data/db/DatabaseProvider;)V", "attachmentDao", "Lcom/vaultkit/data/dao/AttachmentDao;", "getAttachmentDao", "()Lcom/vaultkit/data/dao/AttachmentDao;", "itemDao", "Lcom/vaultkit/data/dao/VaultItemDao;", "getItemDao", "()Lcom/vaultkit/data/dao/VaultItemDao;", "deleteItem", "", "item", "Lcom/vaultkit/data/model/VaultItemEntity;", "(Lcom/vaultkit/data/model/VaultItemEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItemWithAttachments", "Lcom/vaultkit/data/model/VaultItemWithAttachments;", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeItems", "Lkotlinx/coroutines/flow/Flow;", "", "upsertItem", "attachments", "Lcom/vaultkit/data/model/AttachmentEntity;", "(Lcom/vaultkit/data/model/VaultItemEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class VaultRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.data.db.DatabaseProvider databaseProvider = null;
    
    @javax.inject.Inject()
    public VaultRepository(@org.jetbrains.annotations.NotNull()
    com.vaultkit.data.db.DatabaseProvider databaseProvider) {
        super();
    }
    
    private final com.vaultkit.data.dao.VaultItemDao getItemDao() {
        return null;
    }
    
    private final com.vaultkit.data.dao.AttachmentDao getAttachmentDao() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.vaultkit.data.model.VaultItemEntity>> observeItems() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getItemWithAttachments(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.vaultkit.data.model.VaultItemWithAttachments> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object upsertItem(@org.jetbrains.annotations.NotNull()
    com.vaultkit.data.model.VaultItemEntity item, @org.jetbrains.annotations.NotNull()
    java.util.List<com.vaultkit.data.model.AttachmentEntity> attachments, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteItem(@org.jetbrains.annotations.NotNull()
    com.vaultkit.data.model.VaultItemEntity item, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}