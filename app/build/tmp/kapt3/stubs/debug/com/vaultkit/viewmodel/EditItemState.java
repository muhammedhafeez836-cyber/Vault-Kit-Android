package com.vaultkit.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 B2\u00020\u0001:\u0001BB\u00a9\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0002\u0010\u0017J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0005H\u00c6\u0003J\t\u0010-\u001a\u00020\u0005H\u00c6\u0003J\t\u0010.\u001a\u00020\u0005H\u00c6\u0003J\t\u0010/\u001a\u00020\u0005H\u00c6\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007H\u00c6\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0016H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\t\u00102\u001a\u00020\u0005H\u00c6\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u00c6\u0003J\t\u00104\u001a\u00020\tH\u00c6\u0003J\t\u00105\u001a\u00020\tH\u00c6\u0003J\t\u00106\u001a\u00020\u0005H\u00c6\u0003J\t\u00107\u001a\u00020\u0005H\u00c6\u0003J\t\u00108\u001a\u00020\u0005H\u00c6\u0003J\t\u00109\u001a\u00020\u0005H\u00c6\u0003J\u00b2\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00c6\u0001\u00a2\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\t2\b\u0010=\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010>\u001a\u00020?H\u00d6\u0001J\u0006\u0010@\u001a\u00020\u0005J\t\u0010A\u001a\u00020\u0005H\u00d6\u0001R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010%R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010%R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*\u00a8\u0006C"}, d2 = {"Lcom/vaultkit/viewmodel/EditItemState;", "", "type", "Lcom/vaultkit/data/model/VaultItemType;", "title", "", "tags", "", "isPinned", "", "isEmergency", "noteBody", "contactPhone", "contactNotes", "credentialUsername", "credentialPassword", "credentialNotes", "credentialRecovery", "documentNotes", "attachments", "Lcom/vaultkit/viewmodel/AttachmentDraft;", "createdAt", "", "(Lcom/vaultkit/data/model/VaultItemType;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)V", "getAttachments", "()Ljava/util/List;", "getContactNotes", "()Ljava/lang/String;", "getContactPhone", "getCreatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCredentialNotes", "getCredentialPassword", "getCredentialRecovery", "getCredentialUsername", "getDocumentNotes", "()Z", "getNoteBody", "getTags", "getTitle", "getType", "()Lcom/vaultkit/data/model/VaultItemType;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/vaultkit/data/model/VaultItemType;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)Lcom/vaultkit/viewmodel/EditItemState;", "equals", "other", "hashCode", "", "toBodyJson", "toString", "Companion", "app_debug"})
public final class EditItemState {
    @org.jetbrains.annotations.NotNull()
    private final com.vaultkit.data.model.VaultItemType type = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String title = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> tags = null;
    private final boolean isPinned = false;
    private final boolean isEmergency = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String noteBody = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String contactPhone = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String contactNotes = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String credentialUsername = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String credentialPassword = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String credentialNotes = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String credentialRecovery = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String documentNotes = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.vaultkit.viewmodel.AttachmentDraft> attachments = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long createdAt = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.vaultkit.viewmodel.EditItemState.Companion Companion = null;
    
    public EditItemState(@org.jetbrains.annotations.NotNull()
    com.vaultkit.data.model.VaultItemType type, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> tags, boolean isPinned, boolean isEmergency, @org.jetbrains.annotations.NotNull()
    java.lang.String noteBody, @org.jetbrains.annotations.NotNull()
    java.lang.String contactPhone, @org.jetbrains.annotations.NotNull()
    java.lang.String contactNotes, @org.jetbrains.annotations.NotNull()
    java.lang.String credentialUsername, @org.jetbrains.annotations.NotNull()
    java.lang.String credentialPassword, @org.jetbrains.annotations.NotNull()
    java.lang.String credentialNotes, @org.jetbrains.annotations.NotNull()
    java.lang.String credentialRecovery, @org.jetbrains.annotations.NotNull()
    java.lang.String documentNotes, @org.jetbrains.annotations.NotNull()
    java.util.List<com.vaultkit.viewmodel.AttachmentDraft> attachments, @org.jetbrains.annotations.Nullable()
    java.lang.Long createdAt) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.vaultkit.data.model.VaultItemType getType() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTitle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getTags() {
        return null;
    }
    
    public final boolean isPinned() {
        return false;
    }
    
    public final boolean isEmergency() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getNoteBody() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getContactPhone() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getContactNotes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCredentialUsername() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCredentialPassword() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCredentialNotes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCredentialRecovery() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDocumentNotes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vaultkit.viewmodel.AttachmentDraft> getAttachments() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getCreatedAt() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String toBodyJson() {
        return null;
    }
    
    public EditItemState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.vaultkit.data.model.VaultItemType component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component12() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component13() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vaultkit.viewmodel.AttachmentDraft> component14() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component15() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component3() {
        return null;
    }
    
    public final boolean component4() {
        return false;
    }
    
    public final boolean component5() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.vaultkit.viewmodel.EditItemState copy(@org.jetbrains.annotations.NotNull()
    com.vaultkit.data.model.VaultItemType type, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> tags, boolean isPinned, boolean isEmergency, @org.jetbrains.annotations.NotNull()
    java.lang.String noteBody, @org.jetbrains.annotations.NotNull()
    java.lang.String contactPhone, @org.jetbrains.annotations.NotNull()
    java.lang.String contactNotes, @org.jetbrains.annotations.NotNull()
    java.lang.String credentialUsername, @org.jetbrains.annotations.NotNull()
    java.lang.String credentialPassword, @org.jetbrains.annotations.NotNull()
    java.lang.String credentialNotes, @org.jetbrains.annotations.NotNull()
    java.lang.String credentialRecovery, @org.jetbrains.annotations.NotNull()
    java.lang.String documentNotes, @org.jetbrains.annotations.NotNull()
    java.util.List<com.vaultkit.viewmodel.AttachmentDraft> attachments, @org.jetbrains.annotations.Nullable()
    java.lang.Long createdAt) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/vaultkit/viewmodel/EditItemState$Companion;", "", "()V", "from", "Lcom/vaultkit/viewmodel/EditItemState;", "item", "Lcom/vaultkit/data/model/VaultItemWithAttachments;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.vaultkit.viewmodel.EditItemState from(@org.jetbrains.annotations.NotNull()
        com.vaultkit.data.model.VaultItemWithAttachments item) {
            return null;
        }
    }
}