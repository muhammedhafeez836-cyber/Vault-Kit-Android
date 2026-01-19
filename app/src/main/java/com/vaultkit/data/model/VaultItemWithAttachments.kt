package com.vaultkit.data.model

import androidx.room.Embedded
import androidx.room.Relation

data class VaultItemWithAttachments(
    @Embedded val item: VaultItemEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "itemId"
    )
    val attachments: List<AttachmentEntity>
)
